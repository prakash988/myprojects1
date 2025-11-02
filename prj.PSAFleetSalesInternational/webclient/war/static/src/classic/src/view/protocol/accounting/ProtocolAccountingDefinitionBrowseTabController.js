/**
 * Protocol Accounting Definition Browse Tab Controller
 *
 * @author simon.kohout
 * @since 22.05.2023
 */
Ext.define('PSAFS.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolAccountingDefinitionBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel',
		'PSAFS.view.protocol.accounting.ImportProtocolAccountingDefinitionDialog',
		'PSAFS.view.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog'
	],

	uses: [
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils'
	],


	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel.metadata.protocolAccountingDefinitionListExportPermissionLevel.name,
			d.protocolAccountingDefinitionListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel.metadata.protocolAccountingDefinitionDataImportPermissionLevel.name,
			d.protocolAccountingDefinitionDataImportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel.metadata.protocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel.name,
			d.protocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel
		);
	},

	dateColumnRender: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(null, metaData, record);
		return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
	},

	columnFieldDefaultMetadataRender: function (value, metaData, record) {
		const m = PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata,
			state = BC.utils.RecordUtils.idOf(record.get(m.state.name)),
			c = PSAFS.EnumMetadata.protocol.ProtocolAccountingDefinitionState.constants;
		if (c.NEW.name === state) {
			metaData.style += "color: orange;"
		} else if (c.TERMINATED.name === state) {
			metaData.style += "color: red;"
		} else if (c.INACTIVE.name === state) {
			metaData.style += "color: green;"
		} else if (c.OUTDATED.name === state) {
			metaData.style += "color: blue;"
		}
		if (Ext.isObject(value)) {
			const renderer = BC.utils.CommonUtils.keyValueItemRenderer();
			return renderer(value);
		}
		return value;
	},

	inconsistencyRenderer: function (value, field) {
		if (value) {
			return ' <div data-qtip="' + PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.INCONSISTENCYTOOLTIP + '" class="fa fa-exclamation-triangle red">&nbsp;</div>'
		}
		return '';
	},

	onImportButton: function () {
		const me = this,
			v = me.getView();
		this.getViewModel().set('importDocumentId', null);
		let dlg = v.add({ xtype: 'importProtocolAccountingDefinitionDialog' });
		dlg.on('dataChanged', function () {
			me.onRefresh()
		})
		dlg.show();
	},

	onExportButton: function () {
		let me = this,
			vm = me.getViewModel();

		BC.utils.ResourceUtils.generateAndDownloadFile({
			tContext: vm.get('tContext'),
			requestConfig: {
				url: 'protocolAccountingDefinition/readProtocolAccountingDefinitionDataImportTemplate.json',
			}
		}, true);
	},

	onBtnDetail: function (){
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord').getData();
		let dlg = null;
		if(BC.utils.BehaviorUtils.isEnabled(selectedRecord[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.protocolAccountingDefinitionViewingPermissionLevel.name])){
			dlg = v.add({
				xtype: 'psafsProtocolAccountingDefinitionDetailDialog',
				viewModel: {
					data: {
						protocolAccountingDefinitionId: selectedRecord[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.protocolAccountingDefinitionId.name],
					}
				}
			});
		}else if(BC.utils.BehaviorUtils.isEnabled(selectedRecord[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.protocolAccountingDefinitionCreationPermissionLevel.name])){
			dlg = v.add({
				xtype: 'psafsProtocolAccountingDefinitionDetailDialog',
				viewModel: {
					data: {
						dialogMode: BC.utils.BehaviorUtils.modes.create,
						subSubChannelId: selectedRecord[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.subSubChannelId.name],
						promoCodeId: selectedRecord[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.promoCodeId.name]
					}
				}
			});
		}else{
			return;
		}
		dlg.on('refresh', me.onRefresh, me);
		dlg.show();
	},

	onReplaceBtnClick: function (cmp, event) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		if (!event.record) {
			return;
		}

		vm.set('selectedRecord', event.record);
		const selectedRecordData = event.record.getData();

		let dlg = v.add({
			xtype: 'psafsProtocolAccountingDefinitionDetailDialog',
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.create,
					sourceProtocolAccountingDefinitionId: selectedRecordData[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.protocolAccountingDefinitionId.name],
					subSubChannelId: selectedRecordData[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.subSubChannelId.name],
					promoCodeId: selectedRecordData[PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata.promoCodeId.name]
				}
			}
		});
		dlg.on('refresh', me.onRefresh, me);
		dlg.show();
	},
});