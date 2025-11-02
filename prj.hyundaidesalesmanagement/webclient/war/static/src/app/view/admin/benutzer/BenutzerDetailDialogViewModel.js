/**
 * Benutzer detail dialog viewModel
 *
 * @author Ladislav Solana
 * @since 17.01.2019
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBenutzerDetailDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'HDSM.modelGen.admin.DistriktOTOModel',
		'HDSM.modelGen.admin.RegionOTOModel',
		'HDSM.modelGen.admin.BenutzerDetailOTOModel',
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
	},

	formulas: {
		benutzerModificationBehavior : BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.benutzerModificationPermissionLevel.name
		),
	},

	data: {}
});