USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[candidato]    Script Date: 13/04/2025 11:03:12 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[candidato](
	[id] [int] IDENTITY(1,1) NOT NULL,
	[primer_apellido] [varchar](75) NOT NULL,
	[segundo_apellido] [varchar](75) NULL,
	[primer_nombre] [varchar](75) NOT NULL,
	[segundo_nombre] [varchar](75) NULL,
	[correo] [varchar](100) NOT NULL,
	[consentimiento_datos] [bit] NULL,
	[fecha_registro] [date] NULL,
	[fecha_nacimiento] [date] NULL,
 CONSTRAINT [PK_candidato] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO





USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[cargo]    Script Date: 13/04/2025 11:04:12 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[cargo](
	[id] [int] IDENTITY(1,1) NOT NULL,
	[nombre] [varchar](100) NOT NULL,
	[descripcion] [varchar](250) NULL,
	[departamento] [varchar](100) NULL,
 CONSTRAINT [PK_cargo] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO









USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[emocion]    Script Date: 13/04/2025 11:05:50 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[emocion](
	[id] [int] IDENTITY(1,1) NOT NULL,
	[nombre] [varchar](50) NOT NULL,
	[descripcion] [varchar](250) NULL,
 CONSTRAINT [PK_emocion] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO




USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[entrevista]    Script Date: 13/04/2025 11:06:17 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[entrevista](
	[id] [int] IDENTITY(1,1) NOT NULL,
	[id_candidato] [int] NOT NULL,
	[fecha] [datetime] NOT NULL,
	[url_grabacion] [varchar](350) NULL,
	[estado] [varchar](50) NOT NULL,
	[fecha_registro] [date] NULL,
 CONSTRAINT [PK_entrevista] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[entrevista]  WITH CHECK ADD  CONSTRAINT [FK_entrevista_candidato] FOREIGN KEY([id_candidato])
REFERENCES [dbo].[candidato] ([id])
GO

ALTER TABLE [dbo].[entrevista] CHECK CONSTRAINT [FK_entrevista_candidato]
GO



USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[habilidades_blandas]    Script Date: 13/04/2025 11:06:39 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[habilidades_blandas](
	[id] [int] IDENTITY(1,1) NOT NULL,
	[nombre] [varchar](75) NOT NULL,
	[descripcion] [varchar](250) NULL,
 CONSTRAINT [PK_habilidades_blandas] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO



USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[cargo_habilidades_requerida]    Script Date: 13/04/2025 11:06:55 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[cargo_habilidades_requerida](
	[id_cargo] [int] NOT NULL,
	[id_habilidad] [int] NOT NULL
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[cargo_habilidades_requerida]  WITH CHECK ADD  CONSTRAINT [FK_cargo_habilidades_requeridad_cargo] FOREIGN KEY([id_cargo])
REFERENCES [dbo].[cargo] ([id])
GO

ALTER TABLE [dbo].[cargo_habilidades_requerida] CHECK CONSTRAINT [FK_cargo_habilidades_requeridad_cargo]
GO

ALTER TABLE [dbo].[cargo_habilidades_requerida]  WITH CHECK ADD  CONSTRAINT [FK_cargo_habilidades_requeridad_habilidades_blandas] FOREIGN KEY([id_habilidad])
REFERENCES [dbo].[habilidades_blandas] ([id])
GO

ALTER TABLE [dbo].[cargo_habilidades_requerida] CHECK CONSTRAINT [FK_cargo_habilidades_requeridad_habilidades_blandas]
GO


USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[puntuacion_emociones]    Script Date: 13/04/2025 11:07:43 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[puntuacion_emociones](
	[id] [int] NOT NULL,
	[id_candidato] [int] NOT NULL,
	[puntaje_felicidad] [decimal](8, 4) NOT NULL,
	[puntaje_enojo] [decimal](8, 4) NOT NULL,
	[puntaje_disgusto] [decimal](8, 4) NOT NULL,
	[puntaje_miedo] [decimal](8, 4) NOT NULL,
	[puntaje_tristeza] [decimal](8, 4) NOT NULL,
	[puntaje_sorpresa] [decimal](8, 4) NOT NULL,
	[puntaje_neutralidad] [decimal](8, 4) NOT NULL,
 CONSTRAINT [PK_puntuacion_emociones] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[puntuacion_emociones]  WITH CHECK ADD  CONSTRAINT [FK_puntuacion_emociones_candidato] FOREIGN KEY([id_candidato])
REFERENCES [dbo].[candidato] ([id])
GO

ALTER TABLE [dbo].[puntuacion_emociones] CHECK CONSTRAINT [FK_puntuacion_emociones_candidato]
GO


USE [SoftSkillsVisionDataBase]
GO

/****** Object:  Table [dbo].[sesion_analisis_facial]    Script Date: 13/04/2025 11:07:55 a. m. ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[sesion_analisis_facial](
	[id] [int] IDENTITY(1,1) NOT NULL,
	[id_entrevista] [int] NULL,
	[modeloIA_version] [nchar](10) NULL,
	[fecha_inicio_analisis] [datetime] NULL,
	[fecha_fin_analisis] [datetime] NULL,
	[estado] [varchar](50) NOT NULL,
	[observaciones] [varchar](450) NULL,
 CONSTRAINT [PK_sesion_analisis_facial] PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[sesion_analisis_facial]  WITH CHECK ADD  CONSTRAINT [FK_sesion_analisis_facial_entrevista] FOREIGN KEY([id_entrevista])
REFERENCES [dbo].[entrevista] ([id])
GO

ALTER TABLE [dbo].[sesion_analisis_facial] CHECK CONSTRAINT [FK_sesion_analisis_facial_entrevista]
GO

