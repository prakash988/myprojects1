package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarSegmentEO}
 * </p>
 * <p>
 * Description: Car segment EO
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
 * @date 13.12.2020 22:10:58
 */

@Entity
@Table(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarSegmentEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_NULLABLE, unique = true)
	private BCcDataId carSegmentId;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_LENGTH)
	private String carSegmentCode;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_NULLABLE, length = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_LENGTH)
	private String carSegmentName;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	@Type(type = BCcCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	private BCnCarUtilizationType carUtilizationType;

	@Nullable(BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.IS_ESTIMATED_TOTAL_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.IS_ESTIMATED_TOTAL_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.IS_ESTIMATED_TOTAL_NULLABLE)
	private boolean isEstimatedTotal;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_SEGMENT_CONFIGURATION_EO.CAR_SEGMENT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarSegmentConfigurationEO> carSegmentConfigurationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_SEGMENT_DESCRIPTION_EO.CAR_SEGMENT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarSegmentDescriptionEO> carSegmentDescriptionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarSegmentEO}
	 */
	public BCcCarSegmentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarSegmentId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCarSegmentId();
	}

	@Override
	public String getItemCode() {
		return getCarSegmentCode();
	}

	@Override
	public String getItemName() {
		return getCarSegmentName();
	}

	/**
	 * @return the carSegmentId
	 */
	public BCcDataId getCarSegmentId() {
		return carSegmentId;
	}

	/**
	 * @return the carSegmentCode
	 */
	public String getCarSegmentCode() {
		return carSegmentCode;
	}

	/**
	 * @param aCarSegmentCode the carSegmentCode
	 */
	public void setCarSegmentCode(String aCarSegmentCode) {
		carSegmentCode = aCarSegmentCode;
	}

	/**
	 * @return the carSegmentName
	 */
	public String getCarSegmentName() {
		return carSegmentName;
	}

	/**
	 * @param aCarSegmentName the carSegmentName
	 */
	public void setCarSegmentName(String aCarSegmentName) {
		carSegmentName = aCarSegmentName;
	}

	/**
	 * @return the carUtilizationType
	 */
	public BCnCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * @param aCarUtilizationType the carUtilizationType
	 */
	public void setCarUtilizationType(BCnCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}

	/**
	 * @return the estimatedTotal
	 */
	public boolean isEstimatedTotal() {
		return isEstimatedTotal;
	}

	/**
	 * @param aEstimatedTotal the estimatedTotal
	 */
	public void setEstimatedTotal(boolean aEstimatedTotal) {
		isEstimatedTotal = aEstimatedTotal;
	}

	/**
	 * @return the carSegmentConfigurationCollection
	 */
	public Collection<BCcCarSegmentConfigurationEO> getCarSegmentConfigurationCollection() {
		return carSegmentConfigurationCollection;
	}

	/**
	 * @return the carSegmentDescriptionCollection
	 */
	public Collection<BCcCarSegmentDescriptionEO> getCarSegmentDescriptionCollection() {
		return carSegmentDescriptionCollection;
	}

}
