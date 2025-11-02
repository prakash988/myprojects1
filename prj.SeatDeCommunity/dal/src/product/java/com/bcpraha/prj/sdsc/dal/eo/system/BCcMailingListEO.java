package com.bcpraha.prj.sdsc.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;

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
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcMailingListTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMailingListEO}
 * </p>
 * <p>
 * Description: Mailing List EO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/20/2019 2:26 PM
 */
@Entity
@Table(name = BCcgMetadata.DSY_MAILING_LIST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_MAILING_LIST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_MAILING_LIST_ENTITY.SEQUENCE_NAME)
})
public class BCcMailingListEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_MAILING_LIST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_ID_NULLABLE, unique = true)
	private BCcDataId mailingListId;

	@Nullable(BCcgMetadata.DSY_MAILING_LIST_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_MAILING_LIST_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_MAILING_LIST_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_MAILING_LIST_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_CODE_NULLABLE)
	@Type(type = BCcMailingListTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_CODE_NULLABLE, length = BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_CODE_LENGTH)
	private BCnMailingListType mailingListType;

	@OneToMany(mappedBy = BCcgEntityMetadata.MAILING_LIST_ITEM_EO.MAILING_LIST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMailingListItemEO> mailingListItemCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getMailingListId();
	}

	/**
	 * @return the mailingListId
	 */
	public BCcDataId getMailingListId() {
		return mailingListId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the mailingListType
	 */
	public BCnMailingListType getMailingListType() {
		return mailingListType;
	}

	/**
	 * @param aMailingListType the mailingListType
	 */
	public void setMailingListType(BCnMailingListType aMailingListType) {
		mailingListType = aMailingListType;
	}

	/**
	 * @return the mailingListItemCollection
	 */
	public Collection<BCcMailingListItemEO> getMailingListItemCollection() {
		return mailingListItemCollection;
	}

}
