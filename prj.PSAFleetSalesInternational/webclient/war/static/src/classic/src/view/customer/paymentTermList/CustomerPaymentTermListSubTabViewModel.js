/**
 * Customer Payment Term List SubTab ViewModel
 *
 * @author bretislav.kindl
 * @since 24.03.2023
 */
Ext.define('PSAFS.view.customer.paymentTermList.CustomerPaymentTermListSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPaymentTermListSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel'
	],

	stores: {
		paymentDataGridStore: {
			type: 'bcGridStore',
			url: 'paymentTerm/readCustomerPaymentTermBrowse.json',
			model: 'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name
				}
			},
			tContext: '{tContext}'
		},
	},

	formulas: {
		customerPaymentTermViewingPermissionLevel: function (get) {
			const selectedRecord = get('paymentDataSelectedRecord');

			return (selectedRecord && BC.utils.BehaviorUtils.isEnabled(selectedRecord.get(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.customerPaymentTermViewingPermissionLevel.name)))
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},
		customerPaymentTermCancellationPermissionLevel: function (get) {
			const selectedRecord = get('paymentDataSelectedRecord');

			return (selectedRecord && BC.utils.BehaviorUtils.isEnabled(selectedRecord.get(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.customerPaymentTermCancellationPermissionLevel.name)))
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},
		customerPaymentTermTerminationPermissionLevel: function (get) {
			const selectedRecord = get('paymentDataSelectedRecord');

			return (selectedRecord && BC.utils.BehaviorUtils.isEnabled(selectedRecord.get(PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata.customerPaymentTermTerminationPermissionLevel.name)))
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},

		createPaymentTermBtnTooltip: {
			bind: '{' + PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel.metadata.customerPaymentTermCreationProblemList.name + '}',
			get: function (creationProblemList) {
				let r = '';
				if (!Ext.isEmpty(creationProblemList)) {
					for (let i = 0; i < creationProblemList.length; i++) {
						r += creationProblemList[i] + '</br>';
					}
				}
				return (Ext.isEmpty(r)) ? PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGridPanel.btn.createNew.TOOLTIP : r;
			}
		},

		createPaymentTermBtnStyle: {
			bind: '{' + PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel.metadata.customerPaymentTermCreationProblemList.name + '}',
			get: function (creationProblemList) {
				return (Ext.isEmpty(creationProblemList))
					? {}
					: { border: 'solid 1px red' };
			}
		},

		customerVatIdentStyle: function (get) {
			const warningMsg = get('warningMsg'),
				customerVatIdentWarning = get('customerVatIdentWarning');
			let style = '';
			if(!Ext.isEmpty(warningMsg)){
				style += ' border: 1px solid red;'
			}else{
				style += ' border: none;'
			}
			if(customerVatIdentWarning){
				style += ' color: red;'
			}else{
				style += ' color: none;'
			}
			return style;
		},
	},

	data: {
		//customerId    - it is located in parent viewModel
		//------PRIVATE---------------------------------
		customerPaymentTermCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		customerPaymentTermViewingPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		customerPaymentTermCancellationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		customerPaymentTermTerminationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		customerPaymentTermCreationProblemList: null,
		paymentDataGridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerPaymentTermGridViewType.constants.DEFAULT.name
		},
		customerPaymentData: null,
		paymentDataSelectedRecord: null,
		warningMsg: null,
		customerVatIdentWarning: null
	}
});