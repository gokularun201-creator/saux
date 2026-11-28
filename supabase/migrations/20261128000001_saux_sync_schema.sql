-- Saux Cloud Sync Schema & Row-Level Security (Issue #13)
-- Follows Supabase Postgres best practices: RLS enabled on all public tables,
-- TO authenticated policies with (select auth.uid()) scalar subqueries,
-- both USING and WITH CHECK clauses, and indexes on all foreign-key / user_id columns.

create table if not exists public.user_profiles (
    id uuid primary key references auth.users (id) on delete cascade,
    email text not null default '',
    mfa_enabled boolean not null default false,
    updated_at timestamptz not null default now()
);

create table if not exists public.conversations (
    id text primary key,
    user_id uuid not null references auth.users (id) on delete cascade,
    title text not null default '',
    pinned_at bigint,
    archived_at bigint,
    updated_at timestamptz not null default now()
);

create table if not exists public.conversation_turns (
    id text primary key,
    conversation_id text not null references public.conversations (id) on delete cascade,
    user_id uuid not null references auth.users (id) on delete cascade,
    turn_index integer not null,
    role text not null,
    content_json jsonb not null default '{}'::jsonb,
    created_at timestamptz not null default now()
);

create table if not exists public.memories (
    id text primary key,
    user_id uuid not null references auth.users (id) on delete cascade,
    kind text not null,
    text text not null,
    updated_at timestamptz not null default now()
);

-- Indexes for query performance and foreign keys
create index if not exists idx_conversations_user_id on public.conversations (user_id, updated_at desc);
create index if not exists idx_conversation_turns_conv_idx on public.conversation_turns (conversation_id, turn_index);
create index if not exists idx_conversation_turns_user_id on public.conversation_turns (user_id);
create index if not exists idx_memories_user_id on public.memories (user_id, updated_at desc);

-- Enable Row-Level Security on all exposed tables
alter table public.user_profiles enable row level security;
alter table public.conversations enable row level security;
alter table public.conversation_turns enable row level security;
alter table public.memories enable row level security;

-- RLS Policies (TO authenticated, USING + WITH CHECK)
create policy "user_profiles_owner_all"
    on public.user_profiles
    for all
    to authenticated
    using ((select auth.uid()) = id)
    with check ((select auth.uid()) = id);

create policy "conversations_owner_all"
    on public.conversations
    for all
    to authenticated
    using ((select auth.uid()) = user_id)
    with check ((select auth.uid()) = user_id);

create policy "conversation_turns_owner_all"
    on public.conversation_turns
    for all
    to authenticated
    using ((select auth.uid()) = user_id)
    with check ((select auth.uid()) = user_id);

create policy "memories_owner_all"
    on public.memories
    for all
    to authenticated
    using ((select auth.uid()) = user_id)
    with check ((select auth.uid()) = user_id);
