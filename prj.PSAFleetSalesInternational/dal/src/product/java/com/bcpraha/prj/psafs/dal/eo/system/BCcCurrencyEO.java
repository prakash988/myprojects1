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
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCurrencyEO}</p>
 * <p>Description: Currency EO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.7.2020 14:54:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_CURRENCY_ENTITY.ENTITY_NAME)
public class BCcCurrencyEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId currencyId;

	@Nullable(BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_CODE_NULLABLE, length = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_CODE_LENGTH, insertable = false, updatable = false)
	private String currencyCode;

	@Nullable(BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_NAME_NULLABLE, length = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_NAME_LENGTH, insertable = false, updatable = false)
	private String currencyName;

	@Nullable(BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_SYMBOL_NULLABLE)
	@Size(max = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_SYMBOL_LENGTH)
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_SYMBOL_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_SYMBOL_NULLABLE, length = BCcgMetadata.LSY_CURRENCY_ENTITY.CURRENCY_SYMBOL_LENGTH, insertable = false, updatable = false)
	private String currencySymbol;

	@Nullable(BCcgMetadata.LSY_CURRENCY_ENTITY.ISO2_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO2_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO2_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO2_CODE_NULLABLE, length = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO2_CODE_LENGTH, insertable = false, updatable = false)
	private String iso2Code;

	@Nullable(BCcgMetadata.LSY_CURRENCY_ENTITY.ISO3_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO3_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO3_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO3_CODE_NULLABLE, length = BCcgMetadata.LSY_CURRENCY_ENTITY.ISO3_CODE_LENGTH, insertable = false, updatable = false)
	private String iso3Code;

	@Nullable(BCcgMetadata.LSY_CURRENCY_ENTITY.EXTERNAL_CURRENCY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_CURRENCY_ENTITY.EXTERNAL_CURRENCY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_CURRENCY_ENTITY.EXTERNAL_CURRENCY_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_CURRENCY_ENTITY.EXTERNAL_CURRENCY_CODE_NULLABLE, length = BCcgMetadata.LSY_CURRENCY_ENTITY.EXTERNAL_CURRENCY_CODE_LENGTH, insertable = false, updatable = false)
	private String externalCurrencyCode;

	/**
	 * Constructs {@link BCcCurrencyEO}
	 */
	public BCcCurrencyEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCurrencyId();
	}

	/**
	 * @return the currencyId
	 */
	public BCcDataId getCurrencyId() {
		return currencyId;
	}

	@Override
	public BCcDataId getItemId() {
		return getCurrencyId();
	}

	/**
	 * @return the currencyCode
	 */
	public String getCurrencyCode() {
		return currencyCode;
	}

	@Override
	public String getItemCode() {
		return getCurrencyCode();
	}

	/**
	 * @return the currencyName
	 */
	public String getCurrencyName() {
		return currencyName;
	}

	@Override
	public String getItemName() {
		return getCurrencyName();
	}

	/**
	 * @return currency symbol
	 */
	public String getCurrencySymbol() {
		return currencySymbol;
	}

	/**
	 * @param aCurrencySymbol currency symbol
	 */
	public void setCurrencySymbol(String aCurrencySymbol) {
		currencySymbol = aCurrencySymbol;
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
	 * @return the externalCurrencyCode
	 */
	public String getExternalCurrencyCode() {
		return externalCurrencyCode;
	}

	@Override
	public String getExternalItemCode() {
		return getExternalCurrencyCode();
	}
}
