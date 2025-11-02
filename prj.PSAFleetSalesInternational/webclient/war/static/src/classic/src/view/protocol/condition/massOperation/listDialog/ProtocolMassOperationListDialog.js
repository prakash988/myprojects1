/**
 * Protocol Mass Operation List Dialog
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolMassOperationListDialog',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel',
		'PSAFS.view.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialogController',
		'PSAFS.view.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialogViewModel'
	],

	uses: [
		'BC.utils.ResourceUtils'
	],

	viewModel: { type: 'psafsProtocolMassOperationListDialogViewModel' },
	controller: /*  */ 'psafsProtocolMassOperationListDialogController',

	/**
	 * @event datachanged
	 */

	scrollable: true,
	modal: true,
	autoWidth: true,
	autoHeight: true,
	minWidth: 1000,
	maxWidth: 1730,
	minHeight: 500,
	maxHeight: 890,
	height: 700,
	closable: false,

	title: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.TITLE,


	listeners: {
		render: 'onRefresh'
	},

	form: {
		margin: 0,
		padding: 0,
		trackResetOnLoad: true,
		// bindToRecord: 'carModelVersionListDetailData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcBrowseGridPanel',
				height: 500,
				gridConfig: 'later',
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}',
					selection: '{selection}'
				},
				exportConfig: {
					permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel.metadata.protocolMassOperationListExportPermissionLevel.name
				},
				listeners: {
					cellclick: 'onGridCellClick'
				},
				style: {
					border: '1px solid LightGray'
				},
				flex: 1,
				scrollable: true,
				columns: function () {
					const mItem = PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.OPERATIONSTATECHANGEAT,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.operationStateChangeAt.TOOLTIP,
							metadata: mItem.operationStateChangeAt,
							format: BC.utils.DateUtils.formats.DATE_TIME,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.OPERATIONSTATECHANGEDBYUSERNAME,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.operationStateChangedByUserName.TOOLTIP,
							metadata: mItem.createdByUserName,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.CREATEDBYUSERNAME,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.createdByUserName.TOOLTIP,
							metadata: mItem.operationStateChangedByUserName,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.DOCUMENT,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.document.TOOLTIP,
							metadata: mItem.documentId,
							renderer: function (value, metaData, record) {
								if (value) {
									return BC.utils.LinkUtils.generateLink('download', function () {
										BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
											docId: value
										}, true);
									});
								} else {
									return '';
								}
							},
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.PROTOCOLMASSOPERATIONID,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.protocolMassOperationId.TOOLTIP,
							metadata: mItem.protocolMassOperationId,
							renderer: function (value, meta, record) {
								if (value) {
									meta.style = 'background-color: #83786f;cursor: pointer; color: white;    margin: 0px 12px 0px 12px;';
									return PSAFS.i18n.text.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog.column.protocolInfo.BUTTON_TEXT;
								}
								return '';
							},
						})
					]
				}
			}
		]
	}
});