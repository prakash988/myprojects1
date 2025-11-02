/**
 * Car Model Option Assignment Dialog View Model
 *
 * @author bretislav.kindl
 * @since 01.12.2021
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarModelOptionAssignmentDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: '{gridStoreUrl}',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: '{dialogStoreContext}',
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
	},

	formulas: {
		gridStoreUrl: {
			bind: '{jsonControllerName}',
			get: function (jsonControllerName) {
				return jsonControllerName + '/readProtocolCarModelOptionBrowseView.json';
			}
		},
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (mode) {
				let title = PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.TITLE;
				if (mode) {
					title += ' - ' + BC.utils.BehaviorUtils.getModeLabel(mode);
				}
				return title;
			}
		}
	},

	data: {
		carModelOptionAssignmentDetailData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		gridConfig: null,
		editingFlag: false,
		selectedRecord: null,
		dialogContext: null,
		dialogStoreContext: null,
		jsonControllerName: null
	}
});