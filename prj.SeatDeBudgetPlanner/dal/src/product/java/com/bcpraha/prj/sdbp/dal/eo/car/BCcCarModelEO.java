package com.bcpraha.prj.sdbp.dal.eo.car;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelEO}
 * </p>
 * <p>
 * Description: car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 1:06 PM
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelEO extends BCcCommonPersistentEO implements BCiCarBrandDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId carModelId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	private String carModelName;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_LENGTH)
	private String carModelCode;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_BRAND_NULLABLE)
	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_BRAND_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_BRAND_NULLABLE)
	private BCnCarBrand carBrand;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE)
	private BCcExternalDwhCarModelEO externalDwhCarModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_CONTEXT_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelContextEO> carModelContextCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarModelEO}
	 */
	public BCcCarModelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelId();
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName the carModelName to set
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the carModelCode to set
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	@Override
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @param aCarBrand the carBrand
	 */
	public void setCarBrand(BCnCarBrand aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the externalCarModel
	 */
	public BCcExternalDwhCarModelEO getExternalDwhCarModel() {
		return externalDwhCarModel;
	}

	/**
	 * @param aExternalDwhCarModel the externalCarModel to set
	 */
	public void setExternalDwhCarModel(BCcExternalDwhCarModelEO aExternalDwhCarModel) {
		externalDwhCarModel = aExternalDwhCarModel;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the carModelContextCollection
	 */
	public Collection<BCcCarModelContextEO> getCarModelContextCollection() {
		return carModelContextCollection;
	}

}
