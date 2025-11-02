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
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'Ext.util.Format',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.extsys.ExternalSystemLogBrowseViewOTOModel',
		'PSAFS.modelGen.extsys.ExternalSystemLogItemOTOModel',
		'PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel',
		'PSAFS.view.admin.external.ExternalSystemLogBrowseTabController',
		'PSAFS.view.admin.external.ExternalSystemLogBrowseTabViewModel',
		'PSAFS.view.common.component.external.ExternalSystemLogRowExpanderPlugin'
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
			plugins: [{
				ptype: 'psafsExternalSystemLogRowExpanderPlugin',
				expandOnDblClick: false,
				rowBodyTpl: Ext.create('Ext.XTemplate',
					'<table class="systemLogRowExpandPluginTable">',
					'<tr>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.MARKETNAME]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.MANDANT]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.CONTEXTCODE]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.PROCESSEDRECORDCOUNT]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.INSERTEDRECORDCOUNT]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.UPDATEDRECORDCOUNT]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.DELETEDRECORDCOUNT]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.FAILEDRECORDCOUNT]}</th>',
					'<th>{[PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.HASOPERATIONRESULT]}</th>',
					'</tr>',
					'<tpl for="subItemList">',
					'<tr>',
					'<td>{marketName}</td>',
					'<td>{[this.printMandantName(values.mandant)]}</td>',
					'<td>{contextCode}</td>',
					'<td class="alignRight">{processedRecordCount}</td>',
					'<td class="alignRight">{insertedRecordCount}</td>',
					'<td class="alignRight">{updatedRecordCount}</td>',
					'<td class="alignRight">{deletedRecordCount}</td>',
					'<td class="alignRight">{failedRecordCount}</td>',
					'<td style="text-align: center">',
					'<tpl if="hasOperationResult">',
					'{[this.formatInfoIcon(values.externalSystemLogItemId)]}',
					'</tpl>',
					'</td>',
					'</tr>',
					'</tpl>',
					'</table>',
					{
						formatInfoIcon: function (externalSystemLogItemId) {
							let icon = '<i class="fa fa-info-circle"></i>';
							return BC.utils.LinkUtils.generateLink(icon, function () {
								var params = { externalSystemLogItemId: externalSystemLogItemId };

								BC.utils.RequestUtils
									.ajax({
										url: 'admin/readExternalSystemLogOperationResult.json',
										params: BC.utils.RequestUtils.encodeRequestParams(params)
									})
									.then(function (result) {
											var data = result.data;
											if (data.operationResult) {
												BC.utils.MessageUtils.showMsgBox(Ext.apply({
													title: PSAFS.i18n.text.admin.extsys.grid.column.rowExpand.title.HASOPERATIONRESULT,
													msg: data.operationResult,
													type: BC.utils.MessageUtils.types.INFO
												}));
											}
										}
									)
									.done();
							}, null, true);
						},
						printMandantName: function (mandant) {
							if (mandant === null || !mandant.hasOwnProperty('text')) {
								return '';
							} else {
								return mandant.text;
							}
						}
					}),
				rowExpanderVisibilityFn: function (value, gridcell, record) {
					return !Ext.isEmpty(record.get('subItemList'));
				}
			}],
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.extsys.ExternalSystemLogBrowseViewOTOModel.metadata.externalSystemLogListExportPermissionLevel.name
			},

			columns: function () {
				var metaData = PSAFS.modelGen.extsys.ExternalSystemLogItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					PSAFS.component.grid.ColumnFactory.marketFilterColumn(metaData.marketNames, 'admin/readAvailableFilterMarketListExternalSystemLog.json'),
					PSAFS.component.grid.ColumnFactory.brandFilterColumn(metaData.mandants, 'admin/readAvailableFilterMandantListExternalSystemLog.json'),
					getCol({
						text: PSAFS.i18n.text.admin.extsys.grid.column.title.EXTERNALSYSTEMCODE,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.EXTERNALSYSTEMCODE,
						metadata: metaData.externalSystemCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.extsys.grid.column.title.DOCUMENTID,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.DOCUMENTID,
						metadata: metaData.documentId,
						filter: {
							hidden: true
						},
						tdCls: 'iconColumn',
						renderer: 'downloadColumnRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.admin.extsys.grid.column.title.STARTEDAT,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.STARTEDAT,
						metadata: metaData.startedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDAT,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDAT,
						metadata: metaData.performedAt,
						renderer: function (value) {
							return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_TIME);
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDBYUSERNAME,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.PERFORMEDBYUSERNAME,
						metadata: metaData.performedByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.extsys.grid.column.title.PROCESSEDRECORDCOUNT,
						tooltip: PSAFS.i18n.text.admin.extsys.grid.column.title.PROCESSEDRECORDCOUNT,
						metadata: metaData.processedRecordCount,
						cellTooltip: true
					})
				]
			}  //columns end

		}  // browseGrid end
	]
});
