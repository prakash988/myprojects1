package com.bcpraha.prj.psafs.dal.eo.car;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelSetEO}
 * </p>
 * <p>
 * Description: Car model set EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 17.5.2018 21:39:58
 */

@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelSetEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMarketMandantDependentEO,
		BCiDataOriginDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_NULLABLE, unique = true)
	private BCcDataId carModelSetId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_LENGTH)
	private String carModelSetCode;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_LENGTH)
	private String carModelSetName;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_NULLABLE)
	private String carModelSetDescription;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE)
	@Type(type = BCcCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE)
	private BCnCarModelType carModelSetType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.IS_AVAILABLE_FOR_DEALERS_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.IS_AVAILABLE_FOR_DEALERS_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.IS_AVAILABLE_FOR_DEALERS_NULLABLE)
	private boolean isAvailableForDealers;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ORIGIN_TYPE_LENGTH)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.CAR_MODEL_SET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.SORT_ORDER)
	private final Collection<BCcCarModelSetItemEO> carModelSetItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarModelSetEO}
	 */
	public BCcCarModelSetEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelSetId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCarModelSetId();
	}

	@Override
	public String getItemCode() {
		return getCarModelSetCode();
	}

	@Override
	public String getItemName() {
		return getCarModelSetName();
	}

	/**
	 * @return the carModelSetId
	 */
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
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
	 * @return the carModelSetCode
	 */
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * @param aCarModelSetCode the carModelSetCode to set
	 */
	public void setCarModelSetCode(String aCarModelSetCode) {
		carModelSetCode = aCarModelSetCode;
	}

	/**
	 * @return the carModelSetName
	 */
	public String getCarModelSetName() {
		return carModelSetName;
	}

	/**
	 * @param aCarModelSetName the carModelSetName to set
	 */
	public void setCarModelSetName(String aCarModelSetName) {
		carModelSetName = aCarModelSetName;
	}

	/**
	 * @return the carModelSetDescription
	 */
	public String getCarModelSetDescription() {
		return carModelSetDescription;
	}

	/**
	 * @param aCarModelSetDescription the carModelSetDescription to set
	 */
	public void setCarModelSetDescription(String aCarModelSetDescription) {
		carModelSetDescription = aCarModelSetDescription;
	}

	/**
	 * @return the carModelSetType
	 */
	public BCnCarModelType getCarModelSetType() {
		return carModelSetType;
	}

	/**
	 * @param aCarModelSetType the carModelSetType
	 */
	public void setCarModelSetType(BCnCarModelType aCarModelSetType) {
		carModelSetType = aCarModelSetType;
	}

	/**
	 * @return the activity flag
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the activity flag
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the availableForDealers
	 */
	public boolean isAvailableForDealers() {
		return isAvailableForDealers;
	}

	/**
	 * @param aAvailableForDealers the availableForDealers
	 */
	public void setAvailableForDealers(boolean aAvailableForDealers) {
		isAvailableForDealers = aAvailableForDealers;
	}

	/**
	 * @return the origin type
	 */
	@Override
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @param aOriginType the origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * @return the created by user
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changed by user
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changed by user
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the car model set item collection
	 */
	public Collection<BCcCarModelSetItemEO> getCarModelSetItemCollection() {
		return carModelSetItemCollection;
	}

}
