package com.example.data.model

import com.example.R
import kotlin.math.roundToInt

object VallimCatalog {

  const val WHATSAPP_NUMBER = "5519991798790"
  const val PHONE_DISPLAY = "(19) 99179-8790"
  const val PHONE_DIAL = "tel:+5519991798790"
  const val INSTAGRAM_URL = "https://instagram.com/vallimengenharia"
  const val INSTAGRAM_HANDLE = "@vallimengenharia"
  const val ENGINEER_NAME = "Camila Vallim de Melo"
  const val REGION_CAMPINAS = "Região de Campinas · SP"
  const val COVERAGE_BRAZIL = "Projetos em todo o Brasil"

  val metrics = listOf(
    MetricItem(
      value = "20+ anos",
      description = "de engenharia civil no mercado",
    ),
    MetricItem(
      value = "Brasil",
      description = "inteiro atendido em projetos de engenharia",
    ),
    MetricItem(
      value = "5 anos",
      description = "dedicados ao segmento comercial e logístico",
    ),
    MetricItem(
      value = "100% ART",
      description = "dos projetos e laudos com ART no CREA",
    ),
  )

  val services = listOf(
    ServiceItem(
      id = "projeto_estrutural",
      title = "Projeto estrutural e cálculo",
      shortTitle = "Estrutural",
      category = ServiceCategory.DESIGN,
      badge = "CÁLCULO & BIM",
      summary = "Dimensionamento seguro de fundações, pilares, vigas, lajes e estruturas metálicas ou pré-moldadas.",
      description = "Modelagem tridimensional e cálculo estrutural completo para galpões, escritórios, lojas e empreendimentos corporativos, priorizando segurança normativa, economia de insumos e clareza na execução.",
      deliverables = listOf(
        "Modelagem estrutural e memorial de cálculo detalhado",
        "Plantas de fôrma, locação de pilares e cargas nas fundações",
        "Detalhamento completo de armações e quadros de aço",
        "Quantitativo estimado de concreto, aço e materiais",
        "Emissão de ART registrada no CREA",
      ),
      standards = listOf("ABNT NBR 6118", "ABNT NBR 6120", "ABNT NBR 8800", "ABNT NBR 6122"),
      estimatedTimeline = "15 a 30 dias úteis",
      coverage = COVERAGE_BRAZIL,
      blueprintType = BlueprintType.STRUCTURAL_FRAME,
      baseRateMinPerSqm = 16.0,
      baseRateMaxPerSqm = 32.0,
      minimumFee = 3200,
    ),
    ServiceItem(
      id = "projeto_executivo",
      title = "Projeto executivo",
      shortTitle = "Executivo",
      category = ServiceCategory.DESIGN,
      badge = "COMPATIBILIZAÇÃO",
      summary = "Detalhamento de obra pronto para canteiro, com compatibilização entre arquitetura, estrutura e instalações.",
      description = "Conjunto técnico completo voltado à execução sem improvisos: cotas de obra, cortes construtivos, interferências resolvidas em projeto e especificações precisas para contratações e cronograma.",
      deliverables = listOf(
        "Pranchas executivas compatibilizadas em CAD/PDF",
        "Ampliações de áreas críticas e encontros construtivos",
        "Compatibilização com elétrica, hidráulica, HVAC e incêndio",
        "Caderno de especificações técnicas e acabamentos",
        "Emissão de ART de projeto no CREA",
      ),
      standards = listOf("ABNT NBR 16636", "ABNT NBR 15575", "ABNT NBR 6492"),
      estimatedTimeline = "20 a 35 dias úteis",
      coverage = COVERAGE_BRAZIL,
      blueprintType = BlueprintType.EXECUTIVE_GRID,
      baseRateMinPerSqm = 22.0,
      baseRateMaxPerSqm = 44.0,
      minimumFee = 4500,
    ),
    ServiceItem(
      id = "laudo_estrutural",
      title = "Laudo estrutural",
      shortTitle = "Laudo",
      category = ServiceCategory.REPORT,
      badge = "PARECER & ART",
      summary = "Vistorias técnicas, diagnóstico de patologias, trincas, sobrecargas e atestados de estabilidade estrutural.",
      description = "Inspeção criteriosa em edificações comerciais, logísticas e corporativas para identificar manifestações patológicas, comprovar capacidade de carga ou atender exigências contratuais e de seguradoras.",
      deliverables = listOf(
        "Vistoria técnica presencial com registro fotográfico",
        "Diagnóstico de fissuras, recalques, infiltrações ou corrosão",
        "Recomendações de intervenção e plano de manutenção",
        "Parecer técnico assinado pela engenheira responsável",
        "ART registrada no CREA",
      ),
      standards = listOf("ABNT NBR 13752", "ABNT NBR 16747", "ABNT NBR 5674"),
      estimatedTimeline = "5 a 15 dias úteis",
      coverage = REGION_CAMPINAS,
      blueprintType = BlueprintType.INSPECTION_REPORT,
      isReport = true,
    ),
    ServiceItem(
      id = "reforco_estrutural",
      title = "Reforço estrutural",
      shortTitle = "Reforço",
      category = ServiceCategory.EXECUTION,
      badge = "RECUPERAÇÃO",
      summary = "Adequação de capacidade de carga, encamisamento, reforço metálico ou fibra de carbono para novas operações.",
      description = "Soluções calculadas para permitir novos layouts, mezaninos, equipamentos pesados, abertura de vãos em lajes e vigas ou recuperação de elementos comprometidos sem paralisar desnecessariamente a operação.",
      deliverables = listOf(
        "Avaliação da estrutura existente e análise de sobrecarga",
        "Projeto de reforço (aço, graute ou fibra de carbono)",
        "Sequência executiva de escoramento e segurança",
        "Especificação de ancoragens e materiais certificados",
        "ART de projeto e responsabilidade técnica no CREA",
      ),
      standards = listOf("ABNT NBR 6118", "ABNT NBR 8800", "ABNT NBR 16280"),
      estimatedTimeline = "12 a 25 dias úteis",
      coverage = COVERAGE_BRAZIL,
      blueprintType = BlueprintType.REINFORCEMENT,
      baseRateMinPerSqm = 24.0,
      baseRateMaxPerSqm = 48.0,
      minimumFee = 4000,
    ),
    ServiceItem(
      id = "reforma_comercial",
      title = "Reforma comercial completa",
      shortTitle = "Reforma",
      category = ServiceCategory.EXECUTION,
      badge = "OBRA OCUPADA",
      summary = "Arquitetônico, estrutural e instalações integrados para escritórios, lojas e academias, inclusive em ambiente ocupado.",
      description = "Planejamento técnico e gerenciamento de reformas corporativas com foco em prazo contratual, segurança do trabalho e mínima interferência na rotina de clientes e colaboradores.",
      deliverables = listOf(
        "Plano de reforma conforme ABNT NBR 16280",
        "Projetos integrados: arquitetura, estrutura e instalações",
        "Cronograma físico e atendimento a normas de segurança",
        "Acompanhamento técnico de campo e controle de qualidade",
        "ART registrada no CREA",
      ),
      standards = listOf("ABNT NBR 16280", "ABNT NBR 15575", "NR-18"),
      estimatedTimeline = "Sob consulta (cronograma fechado)",
      coverage = "Interior de SP e Campinas",
      blueprintType = BlueprintType.COMMERCIAL_LAYOUT,
      baseRateMinPerSqm = 30.0,
      baseRateMaxPerSqm = 60.0,
      minimumFee = 6000,
    ),
  )

  val portfolio = listOf(
    PortfolioProject(
      id = "centros_logisticos",
      badge = "LOGÍSTICA",
      category = PortfolioCategory.LOGISTICS,
      title = "Centros logísticos de grandes operações",
      subtitle = "Projetos e obras para operações de Mercado Livre, Shopee e Amazon, em ambientes com o padrão de segurança e prazo mais exigente do mercado.",
      challenge = "Atender requisitos rigorosos de segurança do trabalho, carga de piso industrial, prazos contratuais reduzidos e compatibilização em galpões de alta rotatividade operacional.",
      solution = "Desenvolvimento de projetos estruturais e executivos sob medida, validação técnica de interferências, emissão integral de ART e acompanhamento técnico alinhado às normas das operadoras.",
      highlights = listOf(
        "Operações para Mercado Livre, Shopee e Amazon",
        "Piso industrial e estruturas de concreto pré-moldado",
        "Rigor documental, segurança e ART no CREA",
      ),
      relatedServiceId = "projeto_estrutural",
      imageRes = R.drawable.img_logistics_center,
      imageContentDesc = "Interior de centro logístico com pilares de concreto e sinalização amarela de segurança no piso",
      locationLabel = "Operações no Brasil",
      scopeLabel = "Projeto estrutural, executivo e obras",
    ),
    PortfolioProject(
      id = "escritorios_comerciais",
      badge = "COMERCIAL",
      category = PortfolioCategory.COMMERCIAL,
      title = "Escritórios e áreas comerciais",
      subtitle = "Reforma e projeto completo (arquitetônico, estrutural e instalações) para escritórios, lojas e academias, com obra em ambiente ocupado.",
      challenge = "Executar transformações completas em espaços corporativos ativos, respeitando horários restritos, normas condominiais, logística de entulho e prazos de inauguração.",
      solution = "Compatibilização total entre arquitetura, estrutura e instalações elétricas/HVAC antes da mobilização, garantindo previsibilidade de custo e mínima interferência nas equipes.",
      highlights = listOf(
        "Escritórios, lojas e academias",
        "Execução organizada em ambiente ocupado",
        "Escopo integrado: arquitetura, estrutura e instalações",
      ),
      relatedServiceId = "reforma_comercial",
      imageRes = R.drawable.img_commercial_office,
      imageContentDesc = "Escritório comercial moderno com paredes de tijolo, luminárias pendentes e jardineiras verdes",
      locationLabel = "Região de Campinas · SP",
      scopeLabel = "Reforma comercial completa e ART",
    ),
    PortfolioProject(
      id = "galpoes_reforco",
      badge = "ESTRUTURAL",
      category = PortfolioCategory.STRUCTURAL,
      title = "Galpões e reforço de capacidade de carga",
      subtitle = "Dimensionamento de novos mezaninos, bases de equipamentos e reforços metálicos para adequar edificações existentes à expansão operacional.",
      challenge = "Ampliar a área útil e a resistência de estruturas já construídas sem comprometer pilares e fundações originais.",
      solution = "Análise de capacidade residual, cálculo de reforços com perfis metálicos e chumbadores certificados, e detalhamento executivo da sequência de escoramento.",
      highlights = listOf(
        "Mezaninos metálicos e reforços em vigas/pilares",
        "Memorial de cálculo completo conforme ABNT",
        "Redução de risco de paralisação operacional",
      ),
      relatedServiceId = "reforco_estrutural",
      blueprintType = BlueprintType.REINFORCEMENT,
      locationLabel = "Projetos em todo o Brasil",
      scopeLabel = "Cálculo e reforço estrutural",
    ),
    PortfolioProject(
      id = "laudos_estabilidade",
      badge = "LAUDOS",
      category = PortfolioCategory.REPORTS,
      title = "Vistorias e laudos técnicos com ART",
      subtitle = "Avaliação independente de fissuras, deformações, corrosão de armaduras e condições de segurança para liberação de uso e seguros.",
      challenge = "Fornecer diagnóstico técnico objetivo, fundamentado em normas brasileiras e aceito por departamentos jurídicos, condomínios e seguradoras.",
      solution = "Inspeção sistemática in loco, mapeamento fotográfico das manifestações patológicas, classificação de risco e plano de correção priorizado com ART.",
      highlights = listOf(
        "Mapeamento técnico de trincas e patologias",
        "Atestado de estabilidade estrutural",
        "Assinado pela responsável técnica no CREA",
      ),
      relatedServiceId = "laudo_estrutural",
      blueprintType = BlueprintType.INSPECTION_REPORT,
      locationLabel = "Região de Campinas · SP",
      scopeLabel = "Laudo estrutural e parecer técnico",
    ),
  )

  val processSteps = listOf(
    ProcessStep(
      number = "01",
      title = "Briefing técnico",
      description = "Conversa direta com a engenheira Camila Vallim para entender o tipo de obra, prazo e exigências normativas.",
    ),
    ProcessStep(
      number = "02",
      title = "Proposta fechada por escrito",
      description = "Escopo detalhado, entregáveis, cronograma e investimento definidos sem surpresas ou custos ocultos.",
    ),
    ProcessStep(
      number = "03",
      title = "Cálculo, modelagem e revisão",
      description = "Desenvolvimento em BIM/CAD seguindo as normas ABNT com validação técnica das interferências.",
    ),
    ProcessStep(
      number = "04",
      title = "Entrega completa com ART",
      description = "Pranchas executivas, memoriais e Anotação de Responsabilidade Técnica registrada no CREA.",
    ),
  )

  val faqs = listOf(
    FaqItem(
      id = "faq_1",
      question = "A Vallim atende projetos fora de Campinas?",
      answer = "Sim. Desenvolvemos projetos estruturais, executivos e de reforço para todo o Brasil. Vistorias presenciais, laudos técnicos e execução de reformas comerciais têm foco na Região de Campinas e interior de São Paulo.",
    ),
    FaqItem(
      id = "faq_2",
      question = "Todos os projetos e laudos incluem ART no CREA?",
      answer = "Sim, 100% dos projetos, memoriais de cálculo e laudos técnicos são emitidos com ART registrada no CREA pela engenheira civil responsável técnica Camila Vallim de Melo.",
    ),
    FaqItem(
      id = "faq_3",
      question = "Como funciona a proposta fechada por escrito?",
      answer = "Após o envio da arquitetura preliminar ou do resumo da necessidade, enviamos uma proposta formal discriminando exatamente o escopo, prazos de entrega, formas de pagamento e valor fixo, sem surpresas ao longo da obra.",
    ),
    FaqItem(
      id = "faq_4",
      question = "Vocês realizam obras em escritórios ou lojas ocupadas?",
      answer = "Sim. Temos experiência consolidada em reformas comerciais em ambiente ocupado, com planejamento de horários, isolamento de áreas, segurança do trabalho e mínima interferência nas operações do cliente.",
    ),
    FaqItem(
      id = "faq_5",
      question = "Como o valor de um projeto estrutural ou laudo é calculado?",
      answer = "Projetos estruturais e executivos consideram a área construída, o sistema construtivo (concreto, metálico, alvenaria) e a complexidade. Já os laudos variam conforme o porte da edificação, finalidade e necessidade de ensaios tecnológicos.",
    ),
  )

  fun calculateEstimate(
    service: ServiceItem,
    areaSqm: Float,
    system: ConstructionSystem,
    profile: BuildingProfile,
    reportScope: ReportScope,
  ): EstimateResult {
    if (service.isReport) {
      val factor = profile.multiplier
      val minTotal = ((reportScope.minPrice * factor) / 100.0).roundToInt() * 100
      val maxTotal = ((reportScope.maxPrice * factor) / 100.0).roundToInt() * 100
      return EstimateResult(
        minTotal = minTotal,
        maxTotal = maxTotal,
        minDays = reportScope.minDays,
        maxDays = reportScope.maxDays,
        unitNote = "${reportScope.label} · ${profile.label}",
        includedSummary = "Inclui vistoria técnica, registro fotográfico, parecer conclusivo e ART no CREA.",
      )
    }

    val safeArea = areaSqm.toDouble().coerceIn(40.0, 10000.0)
    // Apply modest economy of scale for larger commercial/logistics footprints
    val scaleFactor = when {
      safeArea <= 150 -> 1.10
      safeArea <= 500 -> 1.00
      safeArea <= 1500 -> 0.86
      else -> 0.74
    }
    val combinedMultiplier = system.multiplier * profile.multiplier * scaleFactor
    val rawMin = safeArea * service.baseRateMinPerSqm * combinedMultiplier
    val rawMax = safeArea * service.baseRateMaxPerSqm * combinedMultiplier
    val minTotal = (((rawMin.coerceAtLeast(service.minimumFee.toDouble())) / 100.0).roundToInt()) * 100
    val maxTotal = ((((rawMax.coerceAtLeast(minTotal + 1200.0)) / 100.0).roundToInt()) * 100)
    val minDays = when {
      safeArea <= 250 -> 12
      safeArea <= 800 -> 18
      else -> 25
    }
    val maxDays = minDays + 12

    return EstimateResult(
      minTotal = minTotal,
      maxTotal = maxTotal,
      minDays = minDays,
      maxDays = maxDays,
      unitNote = "${safeArea.roundToInt()} m² · ${system.label}",
      includedSummary = "Referência para ${service.title.lowercase()} com pranchas técnicas e ART no CREA.",
    )
  }
}
