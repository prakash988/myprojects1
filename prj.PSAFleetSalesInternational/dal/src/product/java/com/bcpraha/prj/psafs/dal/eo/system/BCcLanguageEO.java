package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcLanguageEO}</p>
 * <p>Description: Language EO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.7.2020 14:54:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.ENTITY_NAME)
public class BCcLanguageEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId languageId;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_CODE_NULLABLE, length = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_CODE_LENGTH, insertable = false, updatable = false)
	private String languageCode;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_NAME_NULLABLE, length = BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_NAME_LENGTH, insertable = false, updatable = false)
	private String languageName;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.NATIVE_LANGUAGE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LANGUAGE_ENTITY.NATIVE_LANGUAGE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.NATIVE_LANGUAGE_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.NATIVE_LANGUAGE_NAME_NULLABLE, length = BCcgMetadata.LSY_LANGUAGE_ENTITY.NATIVE_LANGUAGE_NAME_LENGTH, insertable = false, updatable = false)
	private String nativeLanguageName;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO2_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO2_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO2_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO2_CODE_NULLABLE, length = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO2_CODE_LENGTH, insertable = false, updatable = false)
	private String iso2Code;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO3_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO3_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO3_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO3_CODE_NULLABLE, length = BCcgMetadata.LSY_LANGUAGE_ENTITY.ISO3_CODE_LENGTH, insertable = false, updatable = false)
	private String iso3Code;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.EXTERNAL_LANGUAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LANGUAGE_ENTITY.EXTERNAL_LANGUAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.EXTERNAL_LANGUAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.EXTERNAL_LANGUAGE_CODE_NULLABLE, length = BCcgMetadata.LSY_LANGUAGE_ENTITY.EXTERNAL_LANGUAGE_CODE_LENGTH, insertable = false, updatable = false)
	private String externalLanguageCode;

	@Nullable(BCcgMetadata.LSY_LANGUAGE_ENTITY.IS_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_LANGUAGE_ENTITY.IS_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_LANGUAGE_ENTITY.IS_SUPPORTED_NULLABLE, insertable = false, updatable = false)
	private boolean isSupported;

	/**
	 * Constructs {@link BCcLanguageEO}
	 */
	public BCcLanguageEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLanguageId();
	}

	/**
	 * @return the languageId
	 */
	public BCcDataId getLanguageId() {
		return languageId;
	}

	@Override
	public BCcDataId getItemId() {
		return getLanguageId();
	}

	/**
	 * @return the languageCode
	 */
	public String getLanguageCode() {
		return languageCode;
	}

	@Override
	public String getItemCode() {
		return getLanguageCode();
	}

	/**
	 * @return the languageName
	 */
	public String getLanguageName() {
		return languageName;
	}

	@Override
	public String getItemName() {
		return getLanguageName();
	}

	/**
	 * @return the nativeLanguageName
	 */
	public String getNativeLanguageName() {
		return nativeLanguageName;
	}

	/**
	 * @return the iso2Code
	 */
	public String getIso2Code() {
		return iso2Code;
	}

	/**
	 * @return the iso3Code
	 */
	public String getIso3Code() {
		return iso3Code;
	}

	/**
	 * @return the externalLanguageCode
	 */
	public String getExternalLanguageCode() {
		return externalLanguageCode;
	}

	/**
	 * @return the supported
	 */
	public boolean isSupported() {
		return isSupported;
	}
}
