package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcBenutzerRolleId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>Title: {@link BCcBenutzerRolleEO}</p>
 * <p>Description: User role EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 22 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ENTITY_NAME)
public class BCcBenutzerRolleEO extends BCcCommonPersistentEO {

	@EmbeddedId
	private BCcBenutzerRolleId benutzerRolleID;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_BENUTZER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_BENUTZER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_BENUTZER__NULLABLE)
	private BCcBenutzerEO benutzer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_ROLLE__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_ROLLE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_ROLLE__NULLABLE)
	private BCcRolleEO benutzerRolle;

	/**
	 * Constructs {@link BCcBenutzerRolleEO}
	 */
	public BCcBenutzerRolleEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getBenutzerRolleID();
	}

	/**
	 * @return the benutzerRolleID
	 */
	public BCcBenutzerRolleId getBenutzerRolleID() {
		return benutzerRolleID;
	}

	/**
	 * @param aId	Benutzer Rolle ID
	 */
	public void setBenutzerRolleId(BCcBenutzerRolleId aId) {
		benutzerRolleID = aId;
	}

	/**
	 * @return the benutzer
	 */
	public BCcBenutzerEO getBenutzer() {
		return benutzer;
	}

	/**
	 * @param aBenutzer the benutzer to set
	 */
	public void setBenutzer(BCcBenutzerEO aBenutzer) {
		benutzer = aBenutzer;
	}

	/**
	 * @return the benutzerRolle
	 */
	public BCcRolleEO getBenutzerRolle() {
		return benutzerRolle;
	}

	/**
	 * @param aBenutzerRolle the benutzerRolle to set
	 */
	public void setBenutzerRolle(BCcRolleEO aBenutzerRolle) {
		benutzerRolle = aBenutzerRolle;
	}

}
