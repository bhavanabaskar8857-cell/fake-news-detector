# Fake News Detector

Classifies news articles as real or fake using TF-IDF and Logistic Regression.

## Results (ISOT dataset, 44,889 articles, 80/20 split)
- Accuracy: 98.34%
- Fake class: precision 0.99, recall 0.98
- Real class: precision 0.98, recall 0.99
- 51 real articles flagged as fake, 98 fake articles missed

## Notes
- "(Reuters)" tags and the subject column were removed to avoid data leakage.
- The dataset mostly covers US political news, so real-world accuracy will be lower.

## Planned
- FastAPI prediction service
- Spring Boot backend with login and history
- Deepfake image detection# fake-news-detector
Deep Learning/Transformers (BERT,RoBERTa)
