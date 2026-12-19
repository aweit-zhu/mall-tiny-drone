# mall-tiny-drone：Drone CI 自動建置與部署練習

用 **Drone CI** 練習 Java 專案的持續整合與部署：推送程式碼後，Drone 自動用 Maven 打包，再透過 SSH 到伺服器建置 Docker 映像檔並重新啟動容器。

> **出處說明**：應用程式本體（`com.macro.mall.tiny` 套件，商品品牌管理＋JWT 登入的小型後台 API）來自開源教學專案 [macrozheng/mall-learning](https://github.com/macrozheng/mall-learning)。我在這個 repo 練習的是 **CI/CD 的部分**：`.drone.yml`、`Dockerfile`、`run.sh`。

## 流程

```
git push ──► Drone CI
             ① package       用 maven:3-jdk-8 執行 mvn clean package，
                             把 jar、Dockerfile、run.sh 複製到共用的建置資料夾
             ② build-start   用 drone-ssh 連到伺服器，執行 run.sh：
                             停止舊容器 → 刪除舊映像檔 → docker build → docker run
```

## 檔案說明

| 檔案 | 說明 |
| --- | --- |
| `.drone.yml` | Drone Pipeline：打包、SSH 部署；Maven 快取掛載到主機，避免每次重新下載依賴 |
| `Dockerfile` | 以 OpenJDK 8 為基底執行 jar |
| `run.sh` | 在伺服器上重建映像檔並啟動容器，log 掛載到主機的 `/mydata/app/mall-tiny-drone/logs` |

SSH 密碼存在 Drone 的 Secret（`ssh_password`），不會寫在 repo 裡。

## 技術

Drone CI、Docker、Maven、Spring Boot 2、MyBatis、Spring Security＋JWT

## 作者

朱偉誌（阿偉）｜資深 Java 全端工程師，專做製造業與零售業的企業系統：ERP 報表、PLM 整合、流程自動化。

- GitHub：[@aweit-zhu](https://github.com/aweit-zhu)
