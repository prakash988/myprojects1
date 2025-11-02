/**
 * Benutzer detail tab viewModel
 *
 * @author Jakub Moravec
 * @since 27.07.2020
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBenutzerDetailTabViewModel',

	requires: [
		'BC.data.LocalGridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'HDSM.modelGen.admin.BenutzerDetailOTOModel',
		'HDSM.modelGen.admin.BenutzerRolleOTOModel',
		'HDSM.modelGen.admin.DistriktOTOModel',
		'HDSM.modelGen.admin.RegionOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		rollenComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readBenutzerRollen.json',
			proxy: {
				extraParams: {
					idBenutzer: '{idBenutzer}',
				}
			}
		},
		distrikteComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readBenutzerDistrikte.json',
			model: 'HDSM.modelGen.admin.DistriktOTOModel',
			proxy: {
				extraParams: {
					idBenutzer: '{idBenutzer}',
				}
			}
		},
		regionenComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readBenutzerRegionen.json',
			model: 'HDSM.modelGen.admin.RegionOTOModel',
			proxy: {
				extraParams: {
					idBenutzer: '{idBenutzer}',
				}
			}
		},
		rollenGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.admin.BenutzerRolleOTOModel'
		},
		distrikteGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.admin.DistriktOTOModel'
		},
		regionenGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.admin.RegionOTOModel'
		}
	},

	formulas: {
		benutzerModificationBehavior : BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.benutzerModificationPermissionLevel.name
		),
	},

	data: {
		masterTabMode: BC.utils.BehaviorUtils.modes.view
	}
});