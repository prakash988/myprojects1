package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcVFDistriktId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>Title: {@link BCcBenutzerVerantwortlichFuerDistriktEO}</p>
 * <p>Description: User distrikt EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1842 $
 * @date 3.2.2013 19:12:58
 */

@Entity
@Table(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ENTITY_NAME)
public class BCcBenutzerVerantwortlichFuerDistriktEO extends BCcCommonPersistentEO {

	@EmbeddedId
	private BCcVFDistriktId idVFDistrikt;

	@Nullable(value = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_DISTRIKT__NULLABLE)
	@Column(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_DISTRIKT__NAME, unique = true, insertable = false, updatable = false)
	private Long idDistrikt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_BENUTZER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_BENUTZER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_BENUTZER__NULLABLE)
	private BCcBenutzerEO benutzer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_DISTRIKT__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_DISTRIKT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_DISTRIKT__NULLABLE)
	private BCcDistriktEO distrikt;

	/**
	 * Constructs {@link BCcBenutzerVerantwortlichFuerDistriktEO}
	 */
	public BCcBenutzerVerantwortlichFuerDistriktEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdVFDistrikt();
	}

	/**
	 * @return the idVFDistrikt
	 */
	public BCcVFDistriktId getIdVFDistrikt() {
		return idVFDistrikt;
	}

	/**
	 * @param aId embedded ID
	 */
	public void setIdVFDistrikt(BCcVFDistriktId aId) {
		idVFDistrikt = aId;
	}

	/**
	 * @return the idRegion
	 */
	public Long getIdDistrikt() {
		return idDistrikt;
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
	 * @return the distrikt
	 */
	public BCcDistriktEO getDistrikt() {
		return distrikt;
	}

	/**
	 * @param aDistrikt the distrikt to set
	 */
	public void setDistrikt(BCcDistriktEO aDistrikt) {
		distrikt = aDistrikt;
		if (aDistrikt != null)
		{
			this.idDistrikt = aDistrikt.getIdDistrikt();
		}
	}

}
