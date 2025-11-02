package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarSegmentDescriptionEO}
 * </p>
 * <p>
 * Description: Car segment description EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 25.05.2021 12:58:58
 */

@Entity
@Table(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarSegmentDescriptionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_ID_NULLABLE, unique = true)
	private BCcDataId carSegmentDescriptionId;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	private BCcCarSegmentEO carSegment;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_NULLABLE, length = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_LENGTH)
	private String carSegmentDescription;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_MODELS_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_MODELS_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_MODELS_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_MODELS_NULLABLE, length = BCcgMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_MODELS_LENGTH)
	private String carModels;

	/**
	 * Constructs {@link BCcCarSegmentDescriptionEO}
	 */
	public BCcCarSegmentDescriptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarSegmentDescriptionId();
	}

	/**
	 * @return the carSegmentConfigurationId
	 */
	public BCcDataId getCarSegmentDescriptionId() {
		return carSegmentDescriptionId;
	}

	/**
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the carSegment
	 */
	public BCcCarSegmentEO getCarSegment() {
		return carSegment;
	}

	/**
	 * @param aCarSegment the carSegment
	 */
	public void setCarSegment(BCcCarSegmentEO aCarSegment) {
		carSegment = aCarSegment;
	}

	/**
	 * @return the carSegmentDescription
	 */
	public String getCarSegmentDescription() {
		return carSegmentDescription;
	}

	/**
	 * @param aCarSegmentDescription the carSegmentDescription
	 */
	public void setCarSegmentDescription(String aCarSegmentDescription) {
		carSegmentDescription = aCarSegmentDescription;
	}

	/**
	 * @return the carModels
	 */
	public String getCarModels() {
		return carModels;
	}

	/**
	 * @param aCarModels the carModels
	 */
	public void setCarModels(String aCarModels) {
		carModels = aCarModels;
	}
}
