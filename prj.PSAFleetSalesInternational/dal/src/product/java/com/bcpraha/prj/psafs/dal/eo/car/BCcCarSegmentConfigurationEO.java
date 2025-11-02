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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarSegmentConfigurationEO}
 * </p>
 * <p>
 * Description: Car segment configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 13.12.2020 22:13:58
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarSegmentConfigurationEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId carSegmentConfigurationId;

	@Nullable(BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	private BCcCarSegmentEO carSegment;

	@Nullable(BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcCarSegmentConfigurationEO}
	 */
	public BCcCarSegmentConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarSegmentConfigurationId();
	}

	/**
	 * @return the carSegmentConfigurationId
	 */
	public BCcDataId getCarSegmentConfigurationId() {
		return carSegmentConfigurationId;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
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
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
