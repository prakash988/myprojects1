package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.dal.common.system.BCcBenutzerRolleEnumBenutzerType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>Title: {@link BCcRolleEO}</p>
 * <p>Description: User role definition EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 100 $
 * @date 3.2.2013 15:58:58
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.ROLLE_ENTITY.ENTITY_NAME)
public class BCcRolleEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.ROLLE_ENTITY.ID_ROLLE__NAME, nullable = BCcgDbMetadata.ROLLE_ENTITY.ID_ROLLE__NULLABLE, unique = true)
	private Long idRolle;

	@Size(max = BCcgDbMetadata.ROLLE_ENTITY.BEZEICHNUNG__LENGTH)
	@Nullable(value = BCcgDbMetadata.ROLLE_ENTITY.BEZEICHNUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.ROLLE_ENTITY.BEZEICHNUNG__NAME)
	private String bezeichnung;

	@Nullable(value = BCcgDbMetadata.ROLLE_ENTITY.PRIORITAET_INDEX__NULLABLE)
	@Column(name = BCcgDbMetadata.ROLLE_ENTITY.PRIORITAET_INDEX__NAME)
	private int prioritaetIndex;

	@Type(type = BCcBenutzerRolleEnumBenutzerType.PATH)
	@Nullable(value = BCcgDbMetadata.ROLLE_ENTITY.PROGRAM_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.ROLLE_ENTITY.PROGRAM_CODE__NAME)
	private BCnBenutzerRolle benutzerRolle;

	/**
	 * Constructs {@link BCcRolleEO}
	 */
	public BCcRolleEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdRolle();
	}

	/**
	 * @return the idRolle
	 */
	public Long getIdRolle() {
		return idRolle;
	}

	@Override
	public Long getItemId() {
		return getIdRolle();
	}

	/**
	 * @return the prioritaetIndex
	 */
	public int getPrioritaetIndex() {
		return prioritaetIndex;
	}

	@Override
	public String getItemCode() {
		return getBenutzerRolle().getItemCode();
	}

	/**
	 * @return the bezeichnung
	 */
	public String getBezeichnung() {
		return bezeichnung;
	}

	@Override
	public String getItemName() {
		return getBezeichnung();
	}

	/**
	 * @return the benutzerRolle
	 */
	public BCnBenutzerRolle getBenutzerRolle() {
		return benutzerRolle;
	}

}
