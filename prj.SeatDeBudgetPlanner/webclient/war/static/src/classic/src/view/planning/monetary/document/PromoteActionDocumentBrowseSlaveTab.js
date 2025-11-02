/**
 * PromoteAction Document
 *
 * @author priyanka.khatawate
 * @since 03-08-2019
 */

Ext.define('SDBP.view.planning.monetary.document.PromoteActionDocumentBrowseSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPromoteActionDocumentBrowseSlaveTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterDateField',
		'BC.utils.DateUtils',
		'Ext.toolbar.Separator',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDocumentItemOTOModel',
		'SDBP.view.planning.monetary.document.PromoteActionDocumentBrowseSlaveTabController',
		'SDBP.view.planning.monetary.document.PromoteActionDocumentBrowseSlaveTabViewModel',
		'SDBP.view.planning.monetary.document.PromoteActionDocumentDetailDialog'
	],

	uses: [
		'BC.utils.ClassicGridUtils'
	],

	viewModel: {
		type: 'sdbpPromoteActionDocumentBrowseSlaveTabViewModel'
	},

	controller: 'sdbpPromoteActionDocumentBrowseSlaveTabController',

	title: SDBP.i18n.text.BEMERKUNGEN_DOKUMENTE1,

	lazyItems: [{
		xtype: 'sdbpPromoteActionDocumentDetailDialog',
		lazyConfigName: 'documentDialog'
	}],

	layout: 'fit',

	items: [{
		xtype: 'bcBrowseGridPanel',
		gridConfig: 'later',
		maskTargetSelector: '[isSlaveTab]',
		bind: {
			store: '{promoteActionDocumentBrowseStore}',
			gridConfig: '{gridConfig}',
			selection: '{selectedRecord}'
		},
		pagingConfig: {
			buttons: [
				BC.component.Button.createButtonNew({
					handler: 'onOpenNew'
				}),
				BC.component.Button.createButtonDetail({
					handler: 'onOpenDetail',
					modeBehavior: undefined,
					disabled: true,
					bind: {
						disabled: '{!selectedRecord}'
					}
				}),
				'-'
			],
			prependButtons: true
		},
		listeners: {
			itemdblclick: 'onOpenDetail'
		},
		columns: function () {

			var getCol = BC.utils.ClassicGridUtils.getColumnByType,
				fDocumentItemOTO = SDBP.modelGen.planning.monetary.action.PromoteActionDocumentItemOTOModel.metadata;

			return [
				getCol({
					text: SDBP.i18n.text.DATUM,
					metadata: fDocumentItemOTO.createdAt,
					filter: {
						xtype: 'bcFilterDateField',
						format: BC.utils.DateUtils.formats.DATE_ONLY
					}
				}),
				getCol({
					text: SDBP.i18n.text.BENUTZER,
					metadata: fDocumentItemOTO.createdByUserName
				}),
				getCol({
					text: SDBP.i18n.text.BEMERKUNG,
					metadata: fDocumentItemOTO.description
				}),
				getCol({
					text: SDBP.i18n.text.VERSION,
					metadata: fDocumentItemOTO.versionNumber
				}),
				getCol({
					text: SDBP.i18n.text.DOKUMENT,
					metadata: fDocumentItemOTO.documentName,
					enableTooltip: false,
					renderer: 'documentColumnRenderer'
				})
			];
		}
	}]
});
