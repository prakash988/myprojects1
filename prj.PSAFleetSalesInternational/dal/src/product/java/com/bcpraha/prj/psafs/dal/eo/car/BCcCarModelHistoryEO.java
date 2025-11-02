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
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelHistoryEO}
 * </p>
 * <p>
 * Description: car model history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/21/2021 8:44 AM
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId carModelHistoryId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_NAME_LENGTH)
	private String carModelName;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	private String carModelDescription;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_ATTRIBUTE_HISTORY_EO.CAR_MODEL_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelAttributeHistoryEO> carModelAttributeHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarModelHistoryEO}
	 */
	public BCcCarModelHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelHistoryId();
	}

	/**
	 * @return car model history identifier
	 */
	public BCcDataId getCarModelHistoryId() {
		return carModelHistoryId;
	}

	/**
	 * @return car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return car model name
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName car model name
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return car model description
	 */
	public String getCarModelDescription() {
		return carModelDescription;
	}

	/**
	 * @param aCarModelDescription car model description
	 */
	public void setCarModelDescription(String aCarModelDescription) {
		carModelDescription = aCarModelDescription;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return attribute history collection
	 */
	public Collection<BCcCarModelAttributeHistoryEO> getCarModelAttributeHistoryCollection() {
		return carModelAttributeHistoryCollection;
	}
}
