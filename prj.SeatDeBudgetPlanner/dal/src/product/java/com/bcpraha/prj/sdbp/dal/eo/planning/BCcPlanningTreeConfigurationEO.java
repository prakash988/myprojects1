package com.bcpraha.prj.sdbp.dal.eo.planning;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningTreeConfigurationEO}
 * </p>
 * <p>
 * Description: Planning Tree Config EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 1.10.2021 8:30
 */

@Entity
@Table(name = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningTreeConfigurationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.PLANNING_TREE_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.PLANNING_TREE_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.PLANNING_TREE_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId planningTreeConfigurationId;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_CONFIG_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_TREE_ITEM_EO.PLANNING_TREE_CONFIGURATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	private final Collection<BCcPlanningTreeItemEO> planningTreeItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPlanningTreeConfigurationEO}
	 */
	public BCcPlanningTreeConfigurationEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningTreeConfigurationId();
	}

	/**
	 * Gets planning tree config id.
	 *
	 * @return the planning tree config id
	 */
	public BCcDataId getPlanningTreeConfigurationId() {
		return planningTreeConfigurationId;
	}

	/**
	 * Gets user.
	 *
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * Sets user.
	 *
	 * @param aUser the user
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the planning instrument collection
	 */
	public Collection<BCcPlanningTreeItemEO> getPlanningTreeItemCollection() {
		return planningTreeItemCollection;
	}
}

