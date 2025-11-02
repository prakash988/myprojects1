/**
 * CustomerPersonCareSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonCareSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPersonCareSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.system.UserKeyValueOTOModel'
	],

	stores: {
		responsibleUserGridStore: {
			type: 'bcGridStore',
			proxy: {
				type: 'memory'
			},
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel'
		},

		responsiblePersonStore: {
			type: 'bcStore',
			url: 'customer/readResponsiblePersonsList.json',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					excludedIds: '{excludedIds}',
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	data: {
		selectedResponsibleUser: null,
		excludedIds: null,
		selectedRecord: null
	}
});