package com.bcpraha.prj.hdsm.bl.facade.system;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgBestellungPhase;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnVertriebKanalTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCsEnumClasses}
 * </p>
 * <p>
 * Description: Contains a definition of all enums that are in the system. It is used in the
 * {@link BCcEnumFacade} which gives information about enums to the presentation layer. If you will
 * add some new enum, you must also add this enum to the list in this class. You have to register a
 * new BCn* if you want use it in the grid.(filtering etc.)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev:$
 * @date 6.10.2010 15:10:26
 */
public class BCsEnumClasses {

	/**
	 * Map of all enum classes - mapped with enum name as the key
	 */
	public static final Map<String, Class<?>> ENUM_CLASS_MAP = Stream.of(
			BCnBenutzerRolle.class,
			BCnExternalSystemDataExportType.class,
			BCnExternalSystemOperationType.class,
			BCnMeineFzgTagenInterval.class,
			BCnMeineFzgBestellungPhase.class,
			BCnMonat.class,
			BCnVertriebKanalTyp.class,
			BCnAnfrageTypProgramCode.class,
			BCnAnfrageAnlassLoesungTyp.class,
			BCnAnfrageStatus.class,
			BCnShowDelivered.class,
			BCnTrueFalseUndefined.class

	).collect(Collectors.toMap(Class::getSimpleName, e -> e));

}
