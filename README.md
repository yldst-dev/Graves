<div align="center">
  <img width="88" height="88" src="images/graves_icon_right.png" alt="Graves icon">
  <img src="images/graves_logo.png" alt="Graves logo">
  <img width="88" height="88" src="images/graves_icon_left.png" alt="Graves icon">
</div>

<div align="center">

# Graves

Paper 26.1.2 환경 기준으로 정리한 마인크래프트 무덤 플러그인입니다.  
사망 시 인벤토리와 경험치를 무덤 형태로 보관하고, 회수 흐름과 표시 요소를 최신 Paper API 기준에 맞춰 유지보수하는 포크입니다.

</div>

<p align="center">
  <img width="49%" src="images/screenshot_1.png" alt="Graves Screenshot 1">
  <img width="49%" src="images/screenshot_2.png" alt="Graves Screenshot 2">
</p>

## 개요

이 저장소는 `Graves` 이름과 `26.1.0` 버전 체계를 사용합니다.  
기본 목적은 최신 Paper 실행 환경에서 무덤 생성, 보관, 회수, 표시 관련 기능을 안정적으로 유지하는 것입니다.

## 주요 기능

- 플레이어 사망 시 아이템과 경험치를 무덤에 저장
- 무덤 블록, 홀로그램, 보호 시간, 자동 회수 등 다양한 동작 지원
- 최신 Paper API 기준의 머리 텍스처, 스컬 프로필, 표시 요소 호환성 반영
- 설정 파일 기반의 무덤 모양, 위치, 메시지, 권한, 동작 세부 조정
- Maven 기반 빌드와 단일 플러그인 JAR 산출물 제공

## 지원 및 검증 환경

| 항목 | 기준 |
| --- | --- |
| 플러그인 이름 | `Graves` |
| 버전 체계 | `26.1.0` |
| 검증 서버 | `Paper 26.1.2` |
| 권장 Java | `Java 25` |
| 빌드 도구 | `Maven` |

## 설치 방법

1. Paper 26.1.2 서버를 준비합니다.
2. `target/Graves-26.1.0.jar` 또는 배포된 JAR 파일을 서버의 `plugins` 폴더에 넣습니다.
3. 서버를 실행하여 `plugins/Graves` 데이터 폴더와 기본 설정을 생성합니다.
4. 필요 시 `plugins/Graves/config`, `plugins/Graves/data` 내부 설정을 조정합니다.

## 빌드 방법

```bash
mvn -DskipTests package
```

빌드가 완료되면 기본 산출물은 아래 경로에 생성됩니다.

```text
target/Graves-26.1.0.jar
```

## 저장소 구조

```text
src/main/java           플러그인 소스 코드
src/main/resources      plugin.yml, 설정, 메시지, 데이터 리소스
libs                    프로젝트에서 참조하는 로컬 라이브러리
images                  README 및 문서용 이미지
pom.xml                 Maven 빌드 설정
```

## 운영 메모

- 최신 Paper 계열에서는 Java 런타임 요구 사항이 높으므로 서버와 로컬 빌드 환경을 함께 확인하는 편이 안전합니다.
- 무덤 블록이 `PLAYER_HEAD`를 사용할 경우 텍스처와 스컬 프로필 적용 경로가 서버 버전에 영향을 받을 수 있습니다.
- 설정 변경 후에는 `/graves reload` 또는 서버 재시작으로 반영 여부를 확인하는 편이 좋습니다.

## 관련 링크

- [GitLab 원본 저장소](https://gitlab.com/ranull/minecraft/graves/)
- [Spigot 리소스 페이지](https://www.spigotmc.org/resources/graves.74208/)

## 라이선스

라이선스 전문은 [LICENSE](LICENSE) 파일에서 확인할 수 있습니다.
