USE CarConfiguratorDB;
GO

IF COL_LENGTH(N'dbo.CarConfigurations', N'ClimateControl') IS NULL
    ALTER TABLE dbo.CarConfigurations
        ADD ClimateControl NVARCHAR(30) NOT NULL
            CONSTRAINT DF_CarConfigurations_ClimateControl DEFAULT N'Без климатроник';
GO

IF COL_LENGTH(N'dbo.CarConfigurations', N'CruiseControl') IS NULL
    ALTER TABLE dbo.CarConfigurations
        ADD CruiseControl NVARCHAR(30) NOT NULL
            CONSTRAINT DF_CarConfigurations_CruiseControl DEFAULT N'Без темпомат';
GO

IF COL_LENGTH(N'dbo.CarConfigurations', N'InteriorTrim') IS NULL
    ALTER TABLE dbo.CarConfigurations
        ADD InteriorTrim NVARCHAR(40) NOT NULL
            CONSTRAINT DF_CarConfigurations_InteriorTrim DEFAULT N'Алуминиева линия';
GO
