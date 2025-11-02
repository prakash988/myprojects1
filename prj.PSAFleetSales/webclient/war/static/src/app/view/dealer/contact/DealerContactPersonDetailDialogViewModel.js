/**
 * DealerContactPersonDetailDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 13-02-2018
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactPersonDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerContactPersonDetailDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.dealer.DealerPersonDetailOTOModel'
	],

	stores: {
		jobListStore: {
			type: 'bcKeyValueStore',
			url: 'system/readJobList.json',
			proxy: {
				extraParams: {
					onlyDealerJobs: true,
					mandantContext: '{mandantContext}'
				}
			}
		},

		salutationStore: {
			type: 'bcKeyValueStore',
			url: 'system/readSalutationList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		dealerPersonsModificationBehavior: {
			bind: {
				modificationBtnBehavior: '{modificationBtnBehavior}',
				dialogMode: '{dealerContactPersonDialogMode}'
			},
			get: function (data) {
				return data.dialogMode === BC.utils.BehaviorUtils.modes.view ? data.modificationBtnBehavior:
					BC.utils.BehaviorUtils.behaviors.HIDDEN
			}
		},

		modificationBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'dealerContactPersonDialogData.' + PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.dealerPersonModificationPermissionLevel.name
		)
	},

	data: {
		dealerContactPersonDialogData: null,
		dealerContactPersonDialogMode: BC.utils.BehaviorUtils.modes.view
	}
});