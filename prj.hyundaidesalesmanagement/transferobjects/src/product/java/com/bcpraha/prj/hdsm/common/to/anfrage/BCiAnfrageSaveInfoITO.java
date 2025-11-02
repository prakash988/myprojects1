package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiAnfrageSaveInfoITO}
 * </p>
 * <p>
 * Description: Insert/update Anfrage data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 07-07-2023 13:16
 */
@PlTO(idProperty = "idAnfrage")
public interface BCiAnfrageSaveInfoITO extends BCiInputDataObject, BCiAbstractKulanzInfoITO {

	// *****************************
	// basic fields

	/**
	 * Defines if Anfrage was turned into kulanz or not
	 * @return
	 */
	@DisableValidation
	@Nullable(value = true)
	Boolean getIstAnfrage();


	// ***************************
	// Freigabe subtab

	/**
	 * @return list of changed Freigaben
	 */
	@Valid
	List<BCiAnfrageFreigabeItemITO> getFreigabeList();


	/**
	 * @return list of bezugItem
	 */
	List<BCiAnfrageBezugItemITO> getBezugList();

	// ***************************
	// Comments

	/**
	 * @return list of comments for the Kulanz
	 */
	@Valid
	List<BCiAnfrageCommentInfoITO> getBemerkungList();

	// ***************************
	// Technical fields

	/**
	 * @return if status is going to be changed from In Bearbeitung to Fertig zur Freigabe,
	 * user can require the application to switch also his Freigabe automatically by switching
	 * status - this is done, if this property is set to true; nothing is done for false and
	 * the property is ignored if the status is not going to be updated in the way described above
	 */
	Boolean getIsUpdateFreigabeRequired();

	/**
	 * getIstGesperrt
	 * @return
	 */
	@DisableValidation
	@Nullable(value = true)
	Boolean getIstGesperrt();


	/**
	 * @return {@link BCcKulanzEO#getLoesung()}
	 */
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.LOESUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.KULANZ_ENTITY.LOESUNG__LENGTH)
	String getLoesung();

	/**
	 * @return {@link BCcKulanzEO#getKulanzAnlassLoesung()}
	 */
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_KULANZ_ANLASS_LOESUNG__NULLABLE)
	BCiCommonLongAndStringITO getKulanzAnlassLoesung();


}
