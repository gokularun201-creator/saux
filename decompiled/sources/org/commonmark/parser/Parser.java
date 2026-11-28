package org.commonmark.parser;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.commonmark.Extension;
import org.commonmark.internal.Definitions;
import org.commonmark.internal.DocumentParser;
import org.commonmark.internal.InlineParserContextImpl;
import org.commonmark.internal.InlineParserImpl;
import org.commonmark.node.Block;
import org.commonmark.node.Node;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.LinkProcessor;
import org.commonmark.parser.block.BlockParserFactory;
import org.commonmark.parser.delimiter.DelimiterProcessor;

/* JADX INFO: loaded from: classes5.dex */
public class Parser {
    private final List<BlockParserFactory> blockParserFactories;
    private final List<DelimiterProcessor> delimiterProcessors;
    private final IncludeSourceSpans includeSourceSpans;
    private final List<InlineContentParserFactory> inlineContentParserFactories;
    private final InlineParserFactory inlineParserFactory;
    private final Set<Character> linkMarkers;
    private final List<LinkProcessor> linkProcessors;
    private final int maxInlineNesting;
    private final int maxOpenBlockParsers;
    private final List<PostProcessor> postProcessors;

    public interface ParserExtension extends Extension {
        void extend(Builder builder);
    }

    private Parser(Builder builder) {
        this.blockParserFactories = DocumentParser.calculateBlockParserFactories(builder.blockParserFactories, builder.enabledBlockTypes);
        InlineParserFactory inlineParserFactory = builder.getInlineParserFactory();
        this.inlineParserFactory = inlineParserFactory;
        this.postProcessors = builder.postProcessors;
        List<InlineContentParserFactory> list = builder.inlineContentParserFactories;
        this.inlineContentParserFactories = list;
        List<DelimiterProcessor> list2 = builder.delimiterProcessors;
        this.delimiterProcessors = list2;
        List<LinkProcessor> list3 = builder.linkProcessors;
        this.linkProcessors = list3;
        Set<Character> set = builder.linkMarkers;
        this.linkMarkers = set;
        this.includeSourceSpans = builder.includeSourceSpans;
        this.maxOpenBlockParsers = builder.maxOpenBlockParsers;
        int i = builder.maxInlineNesting;
        this.maxInlineNesting = i;
        inlineParserFactory.create(new InlineParserContextImpl(list, list2, list3, set, i, new Definitions()));
    }

    public static Builder builder() {
        return new Builder();
    }

    public Node parse(String str) {
        Objects.requireNonNull(str, "input must not be null");
        return postProcess(createDocumentParser().parse(str));
    }

    public Node parseReader(Reader reader) throws IOException {
        Objects.requireNonNull(reader, "input must not be null");
        return postProcess(createDocumentParser().parse(reader));
    }

    private DocumentParser createDocumentParser() {
        return new DocumentParser(this.blockParserFactories, this.inlineParserFactory, this.inlineContentParserFactories, this.delimiterProcessors, this.linkProcessors, this.linkMarkers, this.includeSourceSpans, this.maxOpenBlockParsers, this.maxInlineNesting);
    }

    private Node postProcess(Node node) {
        Iterator<PostProcessor> it = this.postProcessors.iterator();
        while (it.hasNext()) {
            node = it.next().process(node);
        }
        return node;
    }

    public static class Builder {
        private InlineParserFactory inlineParserFactory;
        private final List<BlockParserFactory> blockParserFactories = new ArrayList();
        private final List<InlineContentParserFactory> inlineContentParserFactories = new ArrayList();
        private final List<DelimiterProcessor> delimiterProcessors = new ArrayList();
        private final List<LinkProcessor> linkProcessors = new ArrayList();
        private final List<PostProcessor> postProcessors = new ArrayList();
        private final Set<Character> linkMarkers = new HashSet();
        private Set<Class<? extends Block>> enabledBlockTypes = DocumentParser.getDefaultBlockParserTypes();
        private IncludeSourceSpans includeSourceSpans = IncludeSourceSpans.NONE;
        private int maxOpenBlockParsers = 100;
        private int maxInlineNesting = 100;

        public Parser build() {
            return new Parser(this);
        }

        public Builder extensions(Iterable<? extends Extension> iterable) {
            Objects.requireNonNull(iterable, "extensions must not be null");
            for (Extension extension : iterable) {
                if (extension instanceof ParserExtension) {
                    ((ParserExtension) extension).extend(this);
                }
            }
            return this;
        }

        public Builder enabledBlockTypes(Set<Class<? extends Block>> set) {
            Objects.requireNonNull(set, "enabledBlockTypes must not be null");
            DocumentParser.checkEnabledBlockTypes(set);
            this.enabledBlockTypes = set;
            return this;
        }

        public Builder includeSourceSpans(IncludeSourceSpans includeSourceSpans) {
            this.includeSourceSpans = includeSourceSpans;
            return this;
        }

        public Builder maxOpenBlockParsers(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("maxOpenBlockParsers must be >= 0");
            }
            this.maxOpenBlockParsers = i;
            return this;
        }

        public Builder maxInlineNesting(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("maxInlineNesting must be >= 0");
            }
            this.maxInlineNesting = i;
            return this;
        }

        public Builder customBlockParserFactory(BlockParserFactory blockParserFactory) {
            Objects.requireNonNull(blockParserFactory, "blockParserFactory must not be null");
            this.blockParserFactories.add(blockParserFactory);
            return this;
        }

        public Builder customInlineContentParserFactory(InlineContentParserFactory inlineContentParserFactory) {
            Objects.requireNonNull(inlineContentParserFactory, "inlineContentParser must not be null");
            this.inlineContentParserFactories.add(inlineContentParserFactory);
            return this;
        }

        public Builder customDelimiterProcessor(DelimiterProcessor delimiterProcessor) {
            Objects.requireNonNull(delimiterProcessor, "delimiterProcessor must not be null");
            this.delimiterProcessors.add(delimiterProcessor);
            return this;
        }

        public Builder linkProcessor(LinkProcessor linkProcessor) {
            Objects.requireNonNull(linkProcessor, "linkProcessor must not be null");
            this.linkProcessors.add(linkProcessor);
            return this;
        }

        public Builder linkMarker(Character ch) {
            Objects.requireNonNull(ch, "linkMarker must not be null");
            this.linkMarkers.add(ch);
            return this;
        }

        public Builder postProcessor(PostProcessor postProcessor) {
            Objects.requireNonNull(postProcessor, "postProcessor must not be null");
            this.postProcessors.add(postProcessor);
            return this;
        }

        public Builder inlineParserFactory(InlineParserFactory inlineParserFactory) {
            this.inlineParserFactory = inlineParserFactory;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public InlineParserFactory getInlineParserFactory() {
            InlineParserFactory inlineParserFactory = this.inlineParserFactory;
            return inlineParserFactory != null ? inlineParserFactory : new InlineParserFactory() { // from class: org.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0
                @Override // org.commonmark.parser.InlineParserFactory
                public final InlineParser create(InlineParserContext inlineParserContext) {
                    return new InlineParserImpl(inlineParserContext);
                }
            };
        }
    }
}
