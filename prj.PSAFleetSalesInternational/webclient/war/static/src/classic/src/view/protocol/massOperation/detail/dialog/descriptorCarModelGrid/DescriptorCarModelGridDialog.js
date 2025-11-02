/**
 * Descriptor Car Model Grid Dialog
 *
 * @author bretislav.kindl
 * @since 27.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsDescriptorCarModelGridDialog',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorCarModelItemOTOModel',
		'PSAFS.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialogController',
		'PSAFS.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialogModel'
	],

	viewModel: {
		type: 'psafsDescriptorCarModelGridDialogModel'
	},

	controller: 'psafsDescriptorCarModelGridDialogController',

	title: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.TITLE,
	bind: {
		title: '{dialogTitle}'
	},

	listeners: {
		render: 'onRefresh'
	},

	modal: true,
	scrollable: true,
	//autoHeight: true,
	resizable: true,
	closable: false,

	width: 760,
	height: 540,

	layout: 'fit',

	bbar: [
		'->',
		PSAFS.component.Button.createButtonClose({
			handler: 'onClose'
		})
	],

	dockedItems: [
		{
			xtype: 'box',
			dock: 'top',
			html: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.INFO_TEXT,
			margin: 10
		}
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassOperationGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{descriptorCarModelGridStore}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorCarModelBrowseViewOTOModel.metadata.protocolModificationDescriptorCarModelListExportPermissionLevel.name
			},
			sortable: true,
			enableColumnMove: false,
			scrollable: true,
			columns: function () {
				const m = PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorCarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					{
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.EXISTING_MODELS,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.originalCarModelCode.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.originalCarModelCode.TOOLTIP,
								metadata: m.originalCarModelCode,
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.originalCarModelName.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.originalCarModelName.TOOLTIP,
								metadata: m.originalCarModelName,
								cellTooltip: true
							})
						]
					},
					{
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.REPLACING_MODELS,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.replacingCarModelCode.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.replacingCarModelCode.TOOLTIP,
								metadata: m.replacingCarModelCode,
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.replacingCarModelName.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.replacingCarModelName.TOOLTIP,
								metadata: m.replacingCarModelName,
								cellTooltip: true
							})
						]
					},
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.carModelUpdateRule.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.grid.carModelUpdateRule.TOOLTIP,
						metadata: m.carModelUpdateRule,
						cellTooltip: true,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolMassModificationCarModelUpdateRule.systemName,
							addEmptyValue: true,
						},
					}),
				]
			}
		}
	]

});