<!-- 詳細設計書_シーケンス図_AMGBMB551_改竄防止パラメータ作成業務API -->
詳細設計書_シーケンス図_AMGBMB551_改竄防止パラメータ作成業務API
1. 表紙
<h1 style="text-align:center;"> ネット投票システム(RAISE)／業務APIシーケンス図 改竄防止パラメータ作成業務API </h1> <h3 style="text-align:center;"> 2026年5月29日 第 00.04 版 オッズ・パーク株式会社 </h3>
2. 変更履歴
版数	変更日	変更ID	変更箇所	変更内容	更新者	承認日付	承認者
00.01	2026年5月19日	-	-	Initial creation	FPT QuyVT1	-	-
00.02	2026年5月19日	-	-	Self review fix	FPT QuyVT1	-	-
00.03	2026年5月21日	-	-	Upper review fix	FPT QuyVT1	-	-
00.04	2026年5月29日	-	-	Update for new version 01.02	FPT QuyVT1	-	-
3. インプット資料一覧
No.	資料名	説明
1	API仕様書_AMGBMB551_改竄防止パラメータ作成業務API.md	01.02
2	AMGBMB551_GET_Sbi_Check_Code.yaml	00.01
3	詳細設計書_SbiCheckCodeService_改竄防止パラメータ作成業務API.md	00.04
4	詳細設計書_共通領域項目仕様_op-common-secretsmanager.md	00.01
5	詳細設計書_共通領域項目仕様_op-common-crypto.md	00.01
4. シーケンス図
@startuml AMGBMB551_Sequence_Diagram
!define LIGHTBLUE #E1F5FE
!define LIGHTGREEN #E8F5E9
!define LIGHTORCHID #F3E5F5

title Sequence Diagram: AMGBMB551_改竄防止パラメータ作成業務API

actor "BFF\n（画面API）" as Client

box "API Layer" LIGHTBLUE
    participant "SbiCheckCodeController\n(REST Controller)" as Controller
end box

box "Application Service Layer" LIGHTGREEN
    participant "SbiCheckCodeService\n(Application Service)" as AppService
end box

box "Common Component Layer" LIGHTORCHID
    participant "SecretsManagerService\n(共通部品)" as SecretField
    participant "CryptoService\n(共通部品)" as CryptoService
end box

autonumber

==1.リクエスト処理==

Client -> Controller: GET /member/sbi-check-code
note right
  Request parameters (query string):
  - command (required)
  - considerCode (required)
  - branchBankCode (required)
  - accountNumber (required)
  - lastNameKana (required)
  - firstNameKana (required)
  - dateOfBirth (required)
  - sid (required)
end note
activate Controller

==2.バリデーション==

Controller -> Controller: validateRequestParams()
note right
  Validates all input parameters
end note

alt <b>Invalid Parameters「エラー処理詳細は共通処理一覧(FBCM0001)を参照」</b>
    Controller --> Client: returnError()
else <b>Valid Parameters</b>

    ==3.サービス呼び出し==

    Controller -> AppService: getSbiCheckCode(request)
    activate AppService

    ==4.外部キー取得処理==

    AppService -> SecretField: getSecretField(secretName="SBI", fieldName="authenKey")
    activate SecretField
    note right
      Retrieves the external key for SBI from the secret store.
    end note
    SecretField --> AppService: externalKey
    deactivate SecretField

    ==5.ハッシュデータ構築==

    AppService -> AppService: buildHashData(request, externalKey)
    note right
      Concatenates the following parameters (in order) with systemDateHour and externalKey
      into a single Shift-JIS encoded string:
        command + considerCode + branchBankCode + accountNumber
        + lastNameKana + firstNameKana + dateOfBirth + sid
        + systemDateHour (yyyyMMddHH) + externalKey
      Swaps bytes 10～15 and 30～35 in the resulting byte array.
      Return: byteSwappedData.
    end note

    ==6.ハッシュ化処理==

    AppService -> CryptoService: TBD(byteSwappedData)
    activate CryptoService
    note right
      CryptoService.TBD(byteSwappedData)
      [TODO: OPNEXT88-189041]
    end note
    alt Hashing process successful
      CryptoService --> AppService: sbiCheckCode
      deactivate CryptoService
      AppService --> AppService: build SbiCheckCodeResponse(sbiCheckCode)

    else Hashing process failed「エラー処理詳細は共通処理一覧(FBCM0001)を参照」
      CryptoService --> AppService: returnError()
      deactivate CryptoService
    end

    ==7.レスポンス返却==

    alt <b>sbiCheckCode generated successfully</b>

        AppService --> Controller: return SbiCheckCodeResponse
        deactivate AppService
        Controller --> Client: HTTP 200 OK\n{ status: "OK", data: { sbiCheckCode } }
        deactivate Controller

    else <b>Any other error occurred「エラー処理詳細は共通処理一覧(FBCM0001)を参照」</b>
        AppService --> Controller: returnError()
        deactivate AppService
        Controller --> Client: returnError()
        deactivate Controller
    end

end

@enduml