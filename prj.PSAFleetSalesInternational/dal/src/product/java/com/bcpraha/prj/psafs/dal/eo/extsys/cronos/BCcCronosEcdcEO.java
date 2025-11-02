package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCronosEcdcEO}
 * </p>
 * <p>
 * Description: CRONOS ECDC
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2021 9:21
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosEcdcEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CRONOS_ECDC_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CRONOS_ECDC_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CRONOS_ECDC_ID_NULLABLE, unique = true)
	private BCcDataId cronosEcdcId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_EN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_EN_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_EN_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_EN_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_EN_CODE_LENGTH)
	private String coEnCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIVIA_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIVIA_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIVIA_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIVIA_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIVIA_LENGTH)
	private String feccNumlivia;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_NUMBER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_NUMBER_LENGTH)
	private String coNumber;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMSVP_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMSVP_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMSVP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMSVP_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMSVP_LENGTH)
	private String feccNumsvp;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CN_LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CN_LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CN_LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CN_LAST_NAME_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CN_LAST_NAME_LENGTH)
	private String cnLastName;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_FAMILY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_FAMILY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_FAMILY_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_FAMILY_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_FAMILY_CODE_LENGTH)
	private String vtFamilyCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BODY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BODY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BODY_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BODY_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BODY_CODE_LENGTH)
	private String vtBodyCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BADGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BADGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BADGE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BADGE_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BADGE_CODE_LENGTH)
	private String vtBadgeCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_ENGINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_ENGINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_ENGINE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_ENGINE_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_ENGINE_CODE_LENGTH)
	private String vtEngineCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_GEARBOX_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_GEARBOX_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_GEARBOX_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_GEARBOX_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_GEARBOX_CODE_LENGTH)
	private String vtGearboxCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BASE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BASE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BASE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BASE_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_BASE_CODE_LENGTH)
	private String vtBaseCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_CUSTOMER_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_CUSTOMER_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_CUSTOMER_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_CUSTOMER_CODE_LENGTH)
	private String vtCustomerCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_YEAR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_YEAR_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_YEAR_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_YEAR_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_YEAR_CODE_LENGTH)
	private String vtYearCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_PAINT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_PAINT_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_PAINT_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_PAINT_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_PAINT_CODE_LENGTH)
	private String vtPaintCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_TRIM_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_TRIM_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_TRIM_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_TRIM_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_TRIM_CODE_LENGTH)
	private String vtTrimCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_CREATION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_CREATION_DATE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_CREATION_DATE_NULLABLE)
	private Date coCreationDate;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_TRADE_IN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_TRADE_IN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_TRADE_IN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_TRADE_IN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_TRADE_IN_LENGTH)
	private String coTradeIn;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CODE_VENDEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CODE_VENDEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CODE_VENDEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CODE_VENDEUR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CODE_VENDEUR_LENGTH)
	private String codeVendeur;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_BROKER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_BROKER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_BROKER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_BROKER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_BROKER_LENGTH)
	private String coBroker;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ORIGIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ORIGIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ORIGIN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ORIGIN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ORIGIN_LENGTH)
	private String coOrigin;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.TYPUTIL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.TYPUTIL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.TYPUTIL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.TYPUTIL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.TYPUTIL_LENGTH)
	private String typutil;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS_FLAT4_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS_FLAT4_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS_FLAT4_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS_FLAT4_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS_FLAT4_LENGTH)
	private String vtEquipmentsFlat4;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_COMMERCIAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_COMMERCIAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_COMMERCIAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_COMMERCIAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_COMMERCIAL_LENGTH)
	private String vtCommercial;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_LIBMOTEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_LIBMOTEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_LIBMOTEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_LIBMOTEUR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_LIBMOTEUR_LENGTH)
	private String feccLibmoteur;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP1_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP1_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP1_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP1_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP1_LENGTH)
	private String feccCodop1;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP2_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP2_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP2_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP2_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP2_LENGTH)
	private String feccCodop2;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP3_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP3_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP3_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP3_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP3_LENGTH)
	private String feccCodop3;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP4_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP4_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP4_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP4_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP4_LENGTH)
	private String feccCodop4;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP5_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP5_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP5_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP5_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_CODOP5_LENGTH)
	private String feccCodop5;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP1_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP1_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP1_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP1_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP1_LENGTH)
	private String feccOrigop1;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP2_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP2_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP2_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP2_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP2_LENGTH)
	private String feccOrigop2;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP3_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP3_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP3_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP3_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP3_LENGTH)
	private String feccOrigop3;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP4_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP4_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP4_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP4_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP4_LENGTH)
	private String feccOrigop4;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP5_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP5_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP5_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP5_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_ORIGOP5_LENGTH)
	private String feccOrigop5;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.REMISE_POURCEN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.REMISE_POURCEN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.REMISE_POURCEN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.REMISE_POURCEN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.REMISE_POURCEN_LENGTH)
	private String remisePourcen;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DISCOUNT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DISCOUNT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DISCOUNT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DISCOUNT_LENGTH)
	private String coDiscount;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE1_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE1_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE1_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE1_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE1_LENGTH)
	private String coPromotionCode1;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE2_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE2_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE2_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE2_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_PROMOTION_CODE2_LENGTH)
	private String coPromotionCode2;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DIS_CHANNEL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DIS_CHANNEL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DIS_CHANNEL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DIS_CHANNEL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_DIS_CHANNEL_LENGTH)
	private String coDisChannel;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.DIS_LIBELLE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.DIS_LIBELLE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.DIS_LIBELLE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.DIS_LIBELLE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.DIS_LIBELLE_LENGTH)
	private String disLibelle;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SUB_DIS_CHANNEL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SUB_DIS_CHANNEL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SUB_DIS_CHANNEL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SUB_DIS_CHANNEL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SUB_DIS_CHANNEL_LENGTH)
	private String coSubDisChannel;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SUBDIS_LIBELLE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SUBDIS_LIBELLE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SUBDIS_LIBELLE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SUBDIS_LIBELLE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SUBDIS_LIBELLE_LENGTH)
	private String subdisLibelle;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SSUB_DIS_CHAN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SSUB_DIS_CHAN_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SSUB_DIS_CHAN_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SSUB_DIS_CHAN_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_SSUB_DIS_CHAN_LENGTH)
	private String coSsubDisChan;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SSUBDIS_LIBELLE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SSUBDIS_LIBELLE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SSUBDIS_LIBELLE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SSUBDIS_LIBELLE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.SSUBDIS_LIBELLE_LENGTH)
	private String ssubdisLibelle;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS4_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS4_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS4_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS4_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.VT_EQUIPMENTS4_LENGTH)
	private String vtEquipments4;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMPROT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMPROT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMPROT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMPROT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMPROT_LENGTH)
	private String feccNumprot;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIGPROT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIGPROT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIGPROT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIGPROT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.FECC_NUMLIGPROT_LENGTH)
	private String feccNumligprot;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ACQUISITION_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ACQUISITION_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ACQUISITION_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ACQUISITION_TYPE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.CO_ACQUISITION_TYPE_LENGTH)
	private String coAcquisitionType;

	@Nullable(BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_ECDC_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosEcdcId();
	}

	/**
	 * Gets cronos ecdc id.
	 *
	 * @return the cronos ecdc id
	 */
	public BCcDataId getCronosEcdcId() {
		return cronosEcdcId;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets co en code.
	 *
	 * @return the co en code
	 */
	public String getCoEnCode() {
		return coEnCode;
	}

	/**
	 * Sets co en code.
	 *
	 * @param aCoEnCode the co en code
	 */
	public void setCoEnCode(String aCoEnCode) {
		coEnCode = aCoEnCode;
	}

	/**
	 * Gets fecc numlivia.
	 *
	 * @return the fecc numlivia
	 */
	public String getFeccNumlivia() {
		return feccNumlivia;
	}

	/**
	 * Sets fecc numlivia.
	 *
	 * @param aFeccNumlivia the fecc numlivia
	 */
	public void setFeccNumlivia(String aFeccNumlivia) {
		feccNumlivia = aFeccNumlivia;
	}

	/**
	 * Gets co number.
	 *
	 * @return the co number
	 */
	public String getCoNumber() {
		return coNumber;
	}

	/**
	 * Sets co number.
	 *
	 * @param aCoNumber the co number
	 */
	public void setCoNumber(String aCoNumber) {
		coNumber = aCoNumber;
	}

	/**
	 * Gets fecc numsvp.
	 *
	 * @return the fecc numsvp
	 */
	public String getFeccNumsvp() {
		return feccNumsvp;
	}

	/**
	 * Sets fecc numsvp.
	 *
	 * @param aFeccNumsvp the fecc numsvp
	 */
	public void setFeccNumsvp(String aFeccNumsvp) {
		feccNumsvp = aFeccNumsvp;
	}

	/**
	 * Gets cn last name.
	 *
	 * @return the cn last name
	 */
	public String getCnLastName() {
		return cnLastName;
	}

	/**
	 * Sets cn last name.
	 *
	 * @param aCnLastName the cn last name
	 */
	public void setCnLastName(String aCnLastName) {
		cnLastName = aCnLastName;
	}

	/**
	 * Gets vt family code.
	 *
	 * @return the vt family code
	 */
	public String getVtFamilyCode() {
		return vtFamilyCode;
	}

	/**
	 * Sets vt family code.
	 *
	 * @param aVtFamilyCode the vt family code
	 */
	public void setVtFamilyCode(String aVtFamilyCode) {
		vtFamilyCode = aVtFamilyCode;
	}

	/**
	 * Gets vt body code.
	 *
	 * @return the vt body code
	 */
	public String getVtBodyCode() {
		return vtBodyCode;
	}

	/**
	 * Sets vt body code.
	 *
	 * @param aVtBodyCode the vt body code
	 */
	public void setVtBodyCode(String aVtBodyCode) {
		vtBodyCode = aVtBodyCode;
	}

	/**
	 * Gets vt badge code.
	 *
	 * @return the vt badge code
	 */
	public String getVtBadgeCode() {
		return vtBadgeCode;
	}

	/**
	 * Sets vt badge code.
	 *
	 * @param aVtBadgeCode the vt badge code
	 */
	public void setVtBadgeCode(String aVtBadgeCode) {
		vtBadgeCode = aVtBadgeCode;
	}

	/**
	 * Gets vt engine code.
	 *
	 * @return the vt engine code
	 */
	public String getVtEngineCode() {
		return vtEngineCode;
	}

	/**
	 * Sets vt engine code.
	 *
	 * @param aVtEngineCode the vt engine code
	 */
	public void setVtEngineCode(String aVtEngineCode) {
		vtEngineCode = aVtEngineCode;
	}

	/**
	 * Gets vt gearbox code.
	 *
	 * @return the vt gearbox code
	 */
	public String getVtGearboxCode() {
		return vtGearboxCode;
	}

	/**
	 * Sets vt gearbox code.
	 *
	 * @param aVtGearboxCode the vt gearbox code
	 */
	public void setVtGearboxCode(String aVtGearboxCode) {
		vtGearboxCode = aVtGearboxCode;
	}

	/**
	 * Gets vt base code.
	 *
	 * @return the vt base code
	 */
	public String getVtBaseCode() {
		return vtBaseCode;
	}

	/**
	 * Sets vt base code.
	 *
	 * @param aVtBaseCode the vt base code
	 */
	public void setVtBaseCode(String aVtBaseCode) {
		vtBaseCode = aVtBaseCode;
	}

	/**
	 * Gets vt customer code.
	 *
	 * @return the vt customer code
	 */
	public String getVtCustomerCode() {
		return vtCustomerCode;
	}

	/**
	 * Sets vt customer code.
	 *
	 * @param aVtCustomerCode the vt customer code
	 */
	public void setVtCustomerCode(String aVtCustomerCode) {
		vtCustomerCode = aVtCustomerCode;
	}

	/**
	 * Gets vt year code.
	 *
	 * @return the vt year code
	 */
	public String getVtYearCode() {
		return vtYearCode;
	}

	/**
	 * Sets vt year code.
	 *
	 * @param aVtYearCode the vt year code
	 */
	public void setVtYearCode(String aVtYearCode) {
		vtYearCode = aVtYearCode;
	}

	/**
	 * Gets vt paint code.
	 *
	 * @return the vt paint code
	 */
	public String getVtPaintCode() {
		return vtPaintCode;
	}

	/**
	 * Sets vt paint code.
	 *
	 * @param aVtPaintCode the vt paint code
	 */
	public void setVtPaintCode(String aVtPaintCode) {
		vtPaintCode = aVtPaintCode;
	}

	/**
	 * Gets vt trim code.
	 *
	 * @return the vt trim code
	 */
	public String getVtTrimCode() {
		return vtTrimCode;
	}

	/**
	 * Sets vt trim code.
	 *
	 * @param aVtTrimCode the vt trim code
	 */
	public void setVtTrimCode(String aVtTrimCode) {
		vtTrimCode = aVtTrimCode;
	}

	/**
	 * Gets co creation date.
	 *
	 * @return the co creation date
	 */
	public Date getCoCreationDate() {
		return coCreationDate;
	}

	/**
	 * Sets co creation date.
	 *
	 * @param aCoCreationDate the co creation date
	 */
	public void setCoCreationDate(Date aCoCreationDate) {
		coCreationDate = aCoCreationDate;
	}

	/**
	 * Gets co trade in.
	 *
	 * @return the co trade in
	 */
	public String getCoTradeIn() {
		return coTradeIn;
	}

	/**
	 * Sets co trade in.
	 *
	 * @param aCoTradeIn the co trade in
	 */
	public void setCoTradeIn(String aCoTradeIn) {
		coTradeIn = aCoTradeIn;
	}

	/**
	 * Gets code vendeur.
	 *
	 * @return the code vendeur
	 */
	public String getCodeVendeur() {
		return codeVendeur;
	}

	/**
	 * Sets code vendeur.
	 *
	 * @param aCodeVendeur the code vendeur
	 */
	public void setCodeVendeur(String aCodeVendeur) {
		codeVendeur = aCodeVendeur;
	}

	/**
	 * Gets co broker.
	 *
	 * @return the co broker
	 */
	public String getCoBroker() {
		return coBroker;
	}

	/**
	 * Sets co broker.
	 *
	 * @param aCoBroker the co broker
	 */
	public void setCoBroker(String aCoBroker) {
		coBroker = aCoBroker;
	}

	/**
	 * Gets co origin.
	 *
	 * @return the co origin
	 */
	public String getCoOrigin() {
		return coOrigin;
	}

	/**
	 * Sets co origin.
	 *
	 * @param aCoOrigin the co origin
	 */
	public void setCoOrigin(String aCoOrigin) {
		coOrigin = aCoOrigin;
	}

	/**
	 * Gets typutil.
	 *
	 * @return the typutil
	 */
	public String getTyputil() {
		return typutil;
	}

	/**
	 * Sets typutil.
	 *
	 * @param aTyputil the typutil
	 */
	public void setTyputil(String aTyputil) {
		typutil = aTyputil;
	}

	/**
	 * Gets vt equipments flat 4.
	 *
	 * @return the vt equipments flat 4
	 */
	public String getVtEquipmentsFlat4() {
		return vtEquipmentsFlat4;
	}

	/**
	 * Sets vt equipments flat 4.
	 *
	 * @param aVtEquipmentsFlat4 the vt equipments flat 4
	 */
	public void setVtEquipmentsFlat4(String aVtEquipmentsFlat4) {
		vtEquipmentsFlat4 = aVtEquipmentsFlat4;
	}

	/**
	 * Gets vt commercial.
	 *
	 * @return the vt commercial
	 */
	public String getVtCommercial() {
		return vtCommercial;
	}

	/**
	 * Sets vt commercial.
	 *
	 * @param aVtCommercial the vt commercial
	 */
	public void setVtCommercial(String aVtCommercial) {
		vtCommercial = aVtCommercial;
	}

	/**
	 * Gets fecc libmoteur.
	 *
	 * @return the fecc libmoteur
	 */
	public String getFeccLibmoteur() {
		return feccLibmoteur;
	}

	/**
	 * Sets fecc libmoteur.
	 *
	 * @param aFeccLibmoteur the fecc libmoteur
	 */
	public void setFeccLibmoteur(String aFeccLibmoteur) {
		feccLibmoteur = aFeccLibmoteur;
	}

	/**
	 * Gets fecc codop 1.
	 *
	 * @return the fecc codop 1
	 */
	public String getFeccCodop1() {
		return feccCodop1;
	}

	/**
	 * Sets fecc codop 1.
	 *
	 * @param aFeccCodop1 the fecc codop 1
	 */
	public void setFeccCodop1(String aFeccCodop1) {
		feccCodop1 = aFeccCodop1;
	}

	/**
	 * Gets fecc codop 2.
	 *
	 * @return the fecc codop 2
	 */
	public String getFeccCodop2() {
		return feccCodop2;
	}

	/**
	 * Sets fecc codop 2.
	 *
	 * @param aFeccCodop2 the fecc codop 2
	 */
	public void setFeccCodop2(String aFeccCodop2) {
		feccCodop2 = aFeccCodop2;
	}

	/**
	 * Gets fecc codop 3.
	 *
	 * @return the fecc codop 3
	 */
	public String getFeccCodop3() {
		return feccCodop3;
	}

	/**
	 * Sets fecc codop 3.
	 *
	 * @param aFeccCodop3 the fecc codop 3
	 */
	public void setFeccCodop3(String aFeccCodop3) {
		feccCodop3 = aFeccCodop3;
	}

	/**
	 * Gets fecc codop 4.
	 *
	 * @return the fecc codop 4
	 */
	public String getFeccCodop4() {
		return feccCodop4;
	}

	/**
	 * Sets fecc codop 4.
	 *
	 * @param aFeccCodop4 the fecc codop 4
	 */
	public void setFeccCodop4(String aFeccCodop4) {
		feccCodop4 = aFeccCodop4;
	}

	/**
	 * Gets fecc codop 5.
	 *
	 * @return the fecc codop 5
	 */
	public String getFeccCodop5() {
		return feccCodop5;
	}

	/**
	 * Sets fecc codop 5.
	 *
	 * @param aFeccCodop5 the fecc codop 5
	 */
	public void setFeccCodop5(String aFeccCodop5) {
		feccCodop5 = aFeccCodop5;
	}

	/**
	 * Gets fecc origop 1.
	 *
	 * @return the fecc origop 1
	 */
	public String getFeccOrigop1() {
		return feccOrigop1;
	}

	/**
	 * Sets fecc origop 1.
	 *
	 * @param aFeccOrigop1 the fecc origop 1
	 */
	public void setFeccOrigop1(String aFeccOrigop1) {
		feccOrigop1 = aFeccOrigop1;
	}

	/**
	 * Gets fecc origop 2.
	 *
	 * @return the fecc origop 2
	 */
	public String getFeccOrigop2() {
		return feccOrigop2;
	}

	/**
	 * Sets fecc origop 2.
	 *
	 * @param aFeccOrigop2 the fecc origop 2
	 */
	public void setFeccOrigop2(String aFeccOrigop2) {
		feccOrigop2 = aFeccOrigop2;
	}

	/**
	 * Gets fecc origop 3.
	 *
	 * @return the fecc origop 3
	 */
	public String getFeccOrigop3() {
		return feccOrigop3;
	}

	/**
	 * Sets fecc origop 3.
	 *
	 * @param aFeccOrigop3 the fecc origop 3
	 */
	public void setFeccOrigop3(String aFeccOrigop3) {
		feccOrigop3 = aFeccOrigop3;
	}

	/**
	 * Gets fecc origop 4.
	 *
	 * @return the fecc origop 4
	 */
	public String getFeccOrigop4() {
		return feccOrigop4;
	}

	/**
	 * Sets fecc origop 4.
	 *
	 * @param aFeccOrigop4 the fecc origop 4
	 */
	public void setFeccOrigop4(String aFeccOrigop4) {
		feccOrigop4 = aFeccOrigop4;
	}

	/**
	 * Gets fecc origop 5.
	 *
	 * @return the fecc origop 5
	 */
	public String getFeccOrigop5() {
		return feccOrigop5;
	}

	/**
	 * Sets fecc origop 5.
	 *
	 * @param aFeccOrigop5 the fecc origop 5
	 */
	public void setFeccOrigop5(String aFeccOrigop5) {
		feccOrigop5 = aFeccOrigop5;
	}

	/**
	 * Gets remise pourcen.
	 *
	 * @return the remise pourcen
	 */
	public String getRemisePourcen() {
		return remisePourcen;
	}

	/**
	 * Sets remise pourcen.
	 *
	 * @param aRemisePourcen the remise pourcen
	 */
	public void setRemisePourcen(String aRemisePourcen) {
		remisePourcen = aRemisePourcen;
	}

	/**
	 * Gets co discount.
	 *
	 * @return the co discount
	 */
	public String getCoDiscount() {
		return coDiscount;
	}

	/**
	 * Sets co discount.
	 *
	 * @param aCoDiscount the co discount
	 */
	public void setCoDiscount(String aCoDiscount) {
		coDiscount = aCoDiscount;
	}

	/**
	 * Gets co promotion code 1.
	 *
	 * @return the co promotion code 1
	 */
	public String getCoPromotionCode1() {
		return coPromotionCode1;
	}

	/**
	 * Sets co promotion code 1.
	 *
	 * @param aCoPromotionCode1 the co promotion code 1
	 */
	public void setCoPromotionCode1(String aCoPromotionCode1) {
		coPromotionCode1 = aCoPromotionCode1;
	}

	/**
	 * Gets co promotion code 2.
	 *
	 * @return the co promotion code 2
	 */
	public String getCoPromotionCode2() {
		return coPromotionCode2;
	}

	/**
	 * Sets co promotion code 2.
	 *
	 * @param aCoPromotionCode2 the co promotion code 2
	 */
	public void setCoPromotionCode2(String aCoPromotionCode2) {
		coPromotionCode2 = aCoPromotionCode2;
	}

	/**
	 * Gets co dis channel.
	 *
	 * @return the co dis channel
	 */
	public String getCoDisChannel() {
		return coDisChannel;
	}

	/**
	 * Sets co dis channel.
	 *
	 * @param aCoDisChannel the co dis channel
	 */
	public void setCoDisChannel(String aCoDisChannel) {
		coDisChannel = aCoDisChannel;
	}

	/**
	 * Gets dis libelle.
	 *
	 * @return the dis libelle
	 */
	public String getDisLibelle() {
		return disLibelle;
	}

	/**
	 * Sets dis libelle.
	 *
	 * @param aDisLibelle the dis libelle
	 */
	public void setDisLibelle(String aDisLibelle) {
		disLibelle = aDisLibelle;
	}

	/**
	 * Gets co sub dis channel.
	 *
	 * @return the co sub dis channel
	 */
	public String getCoSubDisChannel() {
		return coSubDisChannel;
	}

	/**
	 * Sets co sub dis channel.
	 *
	 * @param aCoSubDisChannel the co sub dis channel
	 */
	public void setCoSubDisChannel(String aCoSubDisChannel) {
		coSubDisChannel = aCoSubDisChannel;
	}

	/**
	 * Gets subdis libelle.
	 *
	 * @return the subdis libelle
	 */
	public String getSubdisLibelle() {
		return subdisLibelle;
	}

	/**
	 * Sets subdis libelle.
	 *
	 * @param aSubdisLibelle the subdis libelle
	 */
	public void setSubdisLibelle(String aSubdisLibelle) {
		subdisLibelle = aSubdisLibelle;
	}

	/**
	 * Gets co ssub dis chan.
	 *
	 * @return the co ssub dis chan
	 */
	public String getCoSsubDisChan() {
		return coSsubDisChan;
	}

	/**
	 * Sets co ssub dis chan.
	 *
	 * @param aCoSsubDisChan the co ssub dis chan
	 */
	public void setCoSsubDisChan(String aCoSsubDisChan) {
		coSsubDisChan = aCoSsubDisChan;
	}

	/**
	 * Gets ssubdis libelle.
	 *
	 * @return the ssubdis libelle
	 */
	public String getSsubdisLibelle() {
		return ssubdisLibelle;
	}

	/**
	 * Sets ssubdis libelle.
	 *
	 * @param aSsubdisLibelle the ssubdis libelle
	 */
	public void setSsubdisLibelle(String aSsubdisLibelle) {
		ssubdisLibelle = aSsubdisLibelle;
	}

	/**
	 * Gets vt equipments 4.
	 *
	 * @return the vt equipments 4
	 */
	public String getVtEquipments4() {
		return vtEquipments4;
	}

	/**
	 * Sets vt equipments 4.
	 *
	 * @param aVtEquipments4 the vt equipments 4
	 */
	public void setVtEquipments4(String aVtEquipments4) {
		vtEquipments4 = aVtEquipments4;
	}

	/**
	 * Gets fecc numprot.
	 *
	 * @return the fecc numprot
	 */
	public String getFeccNumprot() {
		return feccNumprot;
	}

	/**
	 * Sets fecc numprot.
	 *
	 * @param aFeccNumprot the fecc numprot
	 */
	public void setFeccNumprot(String aFeccNumprot) {
		feccNumprot = aFeccNumprot;
	}

	/**
	 * Gets fecc numligprot.
	 *
	 * @return the fecc numligprot
	 */
	public String getFeccNumligprot() {
		return feccNumligprot;
	}

	/**
	 * Sets fecc numligprot.
	 *
	 * @param aFeccNumligprot the fecc numligprot
	 */
	public void setFeccNumligprot(String aFeccNumligprot) {
		feccNumligprot = aFeccNumligprot;
	}

	/**
	 * Gets co acquisition type.
	 *
	 * @return the co acquisition type
	 */
	public String getCoAcquisitionType() {
		return coAcquisitionType;
	}

	/**
	 * Sets co acquisition type.
	 *
	 * @param aCoAcquisitionType the co acquisition type
	 */
	public void setCoAcquisitionType(String aCoAcquisitionType) {
		coAcquisitionType = aCoAcquisitionType;
	}

	/**
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the a deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets last external system log.
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log.
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}