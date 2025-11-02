package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.apache.commons.lang3.math.NumberUtils;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcApplicationVersionEO}
 * </p>
 * <p>
 * Description:Entity for ApplicationVersionEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author prakash_gangappa
 * @date 31 -03-2023 10:29
 */
@Entity
@Table(name = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcApplicationVersionEO extends BCcCommonPersistentEO implements Comparable<BCcApplicationVersionEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.APPLICATION_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.APPLICATION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.APPLICATION_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId applicationVersionId;

	@Nullable(BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.VERSION_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.VERSION_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.VERSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.VERSION_NUMBER_NULLABLE, length = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.VERSION_NUMBER_LENGTH)
	private String versionNumber;

	@Nullable(BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_APPLICATION_VERSION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	/**
	 * Constructs {@link BCcApplicationVersionEO}
	 */
	public BCcApplicationVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return this.getApplicationVersionId();
	}

	/**
	 * Gets application version id.
	 *
	 * @return the applicationVersionId
	 */
	public BCcDataId getApplicationVersionId() {
		return applicationVersionId;
	}

	/**
	 * Gets version number.
	 *
	 * @return the versionNumber
	 */
	public String getVersionNumber() {
		return versionNumber;
	}

	/**
	 * Sets version number.
	 *
	 * @param aVersionNumber the versionNumber
	 */
	public void setVersionNumber(String aVersionNumber) {
		versionNumber = aVersionNumber;
	}

	/**
	 * Gets created at.
	 *
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	@Override
	public int compareTo(BCcApplicationVersionEO aOther) {
		String[] v1Components = this.getVersionNumber().split("\\.");
		String[] v2Components = aOther.getVersionNumber().split("\\.");

		int minLength = Math.min(v1Components.length, v2Components.length);

		for (int i = 0; i < minLength; i++) {
			boolean isV1Number = NumberUtils.isCreatable(v1Components[i]);
			boolean isV2Number = NumberUtils.isCreatable(v2Components[i]);

			if (isV1Number && isV2Number) {
				int v1Value = Integer.parseInt(v1Components[i]);
				int v2Value = Integer.parseInt(v2Components[i]);
				if (v1Value < v2Value) {
					return -1;
				}
				else if (v1Value > v2Value) {
					return 1;
				}
			}
			else {
				if (isV1Number) {
					return 1;
				}
				if (isV2Number) {
					return -1;
				}

				int compare = String.CASE_INSENSITIVE_ORDER.compare(v1Components[i], v2Components[i]);
				if (compare != 0) {
					return compare;
				}
			}
		}

		return Integer.compare(v1Components.length, v2Components.length);

	}
}
