package com.userapi.config;

import org.hibernate.search.backend.lucene.analysis.LuceneAnalysisConfigurationContext;
import org.hibernate.search.backend.lucene.analysis.LuceneAnalysisConfigurer;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HibernateSearchConfig implements LuceneAnalysisConfigurer {
  @Override
  public void configure(LuceneAnalysisConfigurationContext context) {
    context.normalizer("lowercase")
        .custom()
        .tokenFilter("lowercase");

    context.analyzer("standard")
        .instance(new org.apache.lucene.analysis.standard.StandardAnalyzer());
  }
}
