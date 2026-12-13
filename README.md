# \# 커머스·물류 백엔드 장애 재현 및 해결

# 

# 실제 커머스·물류 서비스에서 발생하는 장애를 직접 재현하고, 해결책을 비교하고, 수치로 검증한 기록입니다.

# 

# \## 문제 목록

# 

# | # | 문제 | 핵심 개념 | 결과 | 정리 |

# |---|------|----------|------|------|

# | 1 | 선착순 쿠폰 초과 발급 | 경쟁 조건, 갱신 손실, synchronized, @Transactional 프록시 | 1,000장 → 100장 | \[글](블로그 링크) · \[PR #2](https://github.com/Hhyuncode/commerce-backend-troubleshooting/pull/2) |

# 

# \## 기술 스택

# 

# Java 21, Spring Boot 4.2, Spring Data JPA, MySQL 8.0, Docker

# 

# \## 실행 방법

# 

# ```bash

# docker compose up -d

# ./gradlew test

# ```

