/**
 * ExternalSystemLogBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 16-02-2018
 */
Ext.define('PSAFS.view.admin.external.ExternalSystemLogBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsExternalSystemLogBrowseTab',

	requires: [
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.extsys.ExternalSystemLogBrowseViewOTOModel',
		'PSAFS.modelGen.extsys.ExternalSystemLogItemOTOModel',
		'PSAFS.view.admin.external.ExternalSystemLogBrowseTabController',
		'PSAFS.view.admin.external.ExternalSystemLogBrowseTabViewModel'
	],

	viewModel: { type: 'psafsExternalSystemLogBrowseTabViewModel' },
	controller: 'psafsExternalSystemLogBrowseTabController',

	title: PSAFS.i18n.text.admin.extsys.title.EXTERNALSYSTEMLOG,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.extsys.ExternalSystemLogBrowseViewOTOModel.metadata.externalSystemLogListExportPermissionLevel.name
			},

			columns: function () {
				var metaData = PSAFS.modelGen.extsys.ExternalSystemLogItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text : PSAFS.i18n.text.admin.extsys.grid.column.title.DOCUMENTID,
						metadata : metaData.documentId,
						filter: {
							hidden: true
						},
						tdCls: 'iconColumn',
						renderer: 'downloadColumnRenderer'
					}),
					getCol({
						text : PSAFS.i18n.text.admin.extsys.grid.column.title.DATAEXPORTTYPE,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.DATAEXPORTTYPE,
						metadata : metaData.dataExportType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.extsys.ExternalSystemDataExportType.systemName,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text : PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDAT,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDAT,
						metadata : metaData.performedAt,
						cellTooltip: true
					}),
					getCol({
						text : PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDBYUSERNAME,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDBYUSERNAME,
						metadata : metaData.performedByUserName,
						cellTooltip: true
					}),
					getCol({
						text : PSAFS.i18n.text.admin.extsys.grid.column.title.PROCESSEDRECORDCOUNT,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.PROCESSEDRECORDCOUNT,
						metadata : metaData.processedRecordCount,
						cellTooltip: true
					})
				]
			}  //columns end

		}  // browseGrid end
	]
});
