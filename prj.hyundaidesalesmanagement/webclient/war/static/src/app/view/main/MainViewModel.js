/**
 * This class is the view model for the Main view of the application.
 */
Ext.define('HDSM.view.main.MainViewModel', {
	extend: 'Ext.app.ViewModel',

	alias: 'viewmodel.hdsmMainViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.EnumMetadata',
		'HDSM.modelGen.session.BenutzerActionPermissionsOTOModel'
	],

	formulas: {
		changeBenutzerRolePermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.session.BenutzerActionPermissionsOTOModel.metadata.changeBenutzerRollePermissionLevel.name
		),
		viewBenutzerBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.session.BenutzerActionPermissionsOTOModel.metadata.viewBenutzerListPermissionLevel.name
		),
		lwPlanerRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('lwPlanerPermission'),
		afsPlanerRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('afsPlanerPermission'),
		vfwPlanerRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('vfwPlanerPermission'),
		vfwFilialenPlanerRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('vfwFilialenPlanerPermission'),
		fbcVfwPlanerRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('fbcVfwPlanerPermission'),
		vbMonitorRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('vbMonitorPermission'),
		reportArchiveRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('reportArchivePermission'),
		meineFzgRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('meineFzgPermission'),
		haendlerRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('haendlerPermission'),
		kundenauftragsbankRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('kundenauftragsbankPermission'),
		bluelinkAktivierungsrateRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('bluelinkAktivierungsratePermission'),
		retailForecastVertriebKanalRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('retailForecastVertriebKanalPermission'),
		retailForecastLimitZieleRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('retailForecastLimitZielePermission'),
		retailForecastErfassungRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('retailForecastErfassungPermission'),
		retailForecastUebersichtRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('retailForecastUebersichtPermission'),
		anfrageRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('anfragePermission'),
		anfrageAnlassRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('anfrageAnlassPermission'),
		kulanzquoteRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('kulanzquotePermission'),
		penetrationsRateRecht: BC.utils.BehaviorUtils.createBehaviorPermissionFormula('penetrationsRatePermission'),

		retailForecastingBehavior: {
			bind: {
				retailForecastVertriebKanalPermission: '{retailForecastVertriebKanalPermission}',
				retailForecastLimitZielePermission: '{retailForecastLimitZielePermission}',
				retailForecastErfassungPermission: '{retailForecastErfassungPermission}',
				retailForecastUebersichtPermission: '{retailForecastUebersichtPermission}',
			},
			get: function (data) {
				if (data.retailForecastVertriebKanalPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.retailForecastLimitZielePermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.retailForecastErfassungPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.retailForecastUebersichtPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				{
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}

				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}

		},

		planerBehavior: {
			bind: {
				lwPlanerPermission: '{lwPlanerPermission}',
				vfwPlanerPermission: '{vfwPlanerPermission}',
				vfwFilialenPlanerPermission: '{vfwFilialenPlanerPermission}',
				fbcVfwPlanerPermission: '{fbcVfwPlanerPermission}',

			},
			get: function (data) {
				if (data.lwPlanerPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.vfwPlanerPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.vfwFilialenPlanerPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.fbcVfwPlanerPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				{
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}

				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}

		}
	},

	data: {
		userName: null,
		benutzer: BC.Benutzer,
		rights: null,
		sysDatenstand: null,
		viewBenutzerListPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		changeBenutzerRollePermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		lwPlanerPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		vfwPlanerPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		vfwFilialenPlanerPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		vbMonitorPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		//TODO
		// bluelinkAktivierungsratePermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		reportArchivePermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		meineFzgPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		haendlerPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		retailForecastVertriebKanalPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		retailForecastLimitZielePermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		retailForecastErfassungPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		retailForecastUebersichtPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		penetrationsRatePermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
});
