IF DB_ID(N'CarConfiguratorDB') IS NULL
    CREATE DATABASE CarConfiguratorDB;
GO

USE CarConfiguratorDB;
GO

IF OBJECT_ID(N'dbo.CarConfigurations', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.CarConfigurations (
        Id                 INT IDENTITY(1,1) PRIMARY KEY,
        ModelName          NVARCHAR(100) NOT NULL,
        TrimLevel          NVARCHAR(50)  NOT NULL,
        FuelType           NVARCHAR(50)  NOT NULL,
        Engine             NVARCHAR(50)  NOT NULL,
        Transmission       NVARCHAR(50)  NOT NULL,
        BodyStyle          NVARCHAR(50)  NOT NULL,
        ExteriorColor      NVARCHAR(50)  NOT NULL,
        InteriorMaterial   NVARCHAR(50)  NOT NULL,
        InteriorColor      NVARCHAR(50)  NOT NULL,
        InfotainmentOption NVARCHAR(50)  NOT NULL,
        ClimateControl     NVARCHAR(30)  NOT NULL CONSTRAINT DF_CarConfigurations_ClimateControl DEFAULT N'Без климатроник',
        CruiseControl      NVARCHAR(30)  NOT NULL CONSTRAINT DF_CarConfigurations_CruiseControl  DEFAULT N'Без темпомат',
        InteriorTrim       NVARCHAR(40)  NOT NULL CONSTRAINT DF_CarConfigurations_InteriorTrim   DEFAULT N'Алуминиева линия'
    );
END
GO

IF NOT EXISTS (SELECT 1 FROM dbo.CarConfigurations)
INSERT INTO dbo.CarConfigurations
    (ModelName, TrimLevel, FuelType, Engine, Transmission, BodyStyle,
     ExteriorColor, InteriorMaterial, InteriorColor, InfotainmentOption,
     ClimateControl, CruiseControl, InteriorTrim)
VALUES
    (N'Saab 9-5 NG', N'Aero',   N'Бензин', N'2.8 V6 Turbo 330hp', N'Автоматична',        N'Седан',     N'Черен', N'Пълна кожа', N'Черен', N'Навигация', N'Климатроник',     N'Темпомат',     N'Карбон'),
    (N'Saab 9-5 NG', N'Vector', N'Дизел',  N'2.0 TTiD 190hp',     N'Ръчна',              N'Комби',     N'Сив',   N'Полукожен',  N'Бежов', N'Радио',     N'Климатроник',     N'Темпомат',     N'Тъмен махагон'),
    (N'Saab 9-5 NG', N'Linear', N'Бензин', N'1.6 Turbo 180hp',    N'Ръчна',              N'Седан',     N'Бял',   N'Плат',       N'Сив',   N'Радио',     N'Без климатроник', N'Без темпомат', N'Алуминиева линия'),
    (N'Saab 9-3',    N'Aero',   N'Бензин', N'2.8T V6 XWD 280hp',  N'6-степенен автоматик', N'Кабриолет', N'Син',   N'Пълна кожа', N'Бежов', N'Навигация', N'Климатроник',     N'Темпомат',     N'Светъл махагон');
GO
