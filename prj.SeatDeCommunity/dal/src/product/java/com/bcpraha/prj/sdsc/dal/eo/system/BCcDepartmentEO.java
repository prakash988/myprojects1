package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcDepartmentEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDepartmentEO}
 * </p>
 * <p>
 * Description: Department EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 13.9.2020 22:31
 */
@Entity
@Table(name = BCcgMetadata.LSY_DEPARTMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_DEPARTMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_DEPARTMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcDepartmentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_DEPARTMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_NULLABLE, unique = true)
	private BCcDataId departmentId;

	@Nullable(BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_NULLABLE)
	private String departmentCode;

	@Nullable(BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_NAME_NULLABLE)
	private String departmentName;

	@Type(type = BCcDepartmentEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_NULLABLE, length = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_CODE_LENGTH, insertable = false, updatable = false)
	private BCnDepartment department;

	@Override
	protected Object getBusinessKey() {
		return getDepartmentId();
	}

	/**
	 * Constructs {@link BCcDepartmentEO}
	 */
	public BCcDepartmentEO() {
		super();
	}

	/**
	 * @return the departmentId
	 */
	public BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * @return the departmentCode
	 */
	public String getDepartmentCode() {
		return departmentCode;
	}

	/**
	 * @param aDepartmentCode the departmentCode
	 */
	public void setDepartmentCode(String aDepartmentCode) {
		departmentCode = aDepartmentCode;
	}

	/**
	 * @return the departmentName
	 */
	public String getDepartmentName() {
		return departmentName;
	}

	/**
	 * @param aDepartmentName the departmentName
	 */
	public void setDepartmentName(String aDepartmentName) {
		departmentName = aDepartmentName;
	}

	/**
	 * @return the department
	 */
	public BCnDepartment getDepartment() {
		return department;
	}
}
