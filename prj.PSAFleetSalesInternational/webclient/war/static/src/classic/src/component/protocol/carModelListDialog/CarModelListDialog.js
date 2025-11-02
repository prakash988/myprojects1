/**
 * Car Model List Dialog
 *
 * @author bretislav.kindl
 * @since 21.02.2022
 */
Ext.define('PSAFS.component.protocol.carModelListDialog.CarModelListDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarModelListDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.grid.column.Check',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.protocol.carModelListDialog.CarModelListDialogController',
		'PSAFS.component.protocol.carModelListDialog.CarModelListDialogViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel'
	],

	viewModel: { type: 'psafsCarModelListDialogViewModel' },
	controller: 'psafsCarModelListDialogController',

	width: 850,
	//height: 700,
	title: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.TITLE,
	closable: false,

	listeners: {
		render: 'onRefresh'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseButton',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
			PSAFS.component.Button.createButtonNext({
				handler: 'onOkButton',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				margin: '0 0 10 0',
				defaults: {
					margin: '0 5 0 0',
				},
				items: [
					PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.btn.SELECT_ALL,
						handler: 'onSelectAllButton',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					}),
					PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.btn.SELECT_NONE,
						handler: 'onSelectNoneButton',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					}),
					PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.btn.INVERT,
						handler: 'onInvertButton',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				]
			},
			{
				xtype: 'bcBrowseGridPanel',
				flex: 1,
				maxHeight: 480,
				bind: {
					store: '{gridStore}',
					selection: '{selectedRecord}'
				},
				scrollable: 'y',
				gridConfig: null,
				exportConfig: null,
				listeners: {
					celldblclick: 'onColumnClick'
				},
				pagingConfig: null,
				columns: function () {
					var metaData = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata,
						getCol = function (col, skipDefault) {
							if (!skipDefault) {
								col = BC.utils.ClassicGridUtils.getColumnByType(col);
							}
							col.filter = Ext.apply({}, col.filter);
							return col;
						};

					return [
						// getCol({
						// 	text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.SELECTED,
						// 	tooltip: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.tooltip.SELECTED,
						// 	metadata: metaData.selected,
						// 	width: 120,
						// 	iconMapper: PSAFS.IconClassMap,
						// 	iconOnly: true,
						// 	filter: {
						// 		xtype: 'bcBooleanCombo',
						// 		iconMapper: PSAFS.IconClassMap,
						// 		addEmptyValue: true
						// 	},
						// 	cellTooltip: true
						// }),
						getCol({
							xtype: 'checkcolumn',
							text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.SELECTED,
							tooltip: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.tooltip.SELECTED,
							metadata: metaData.selected,
							width: 120,
							sortable: false,
							filter: {
								xtype: 'bcBooleanCombo',
								iconMapper: PSAFS.IconClassMap,
								addEmptyValue: true
							},
						}),
						getCol({
							text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.CARMODELCODE,
							tooltip: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.tooltip.CARMODELCODE,
							metadata: metaData.carModelCode,
							width: 120,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.CARMODELNAME,
							tooltip: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.tooltip.CARMODELNAME,
							metadata: metaData.carModelName,
							width: 220,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.CARLINECODE,
							tooltip: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.tooltip.CARLINECODE,
							metadata: metaData.carLineCode,
							width: 120,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.CARUTILIZATIONCODE,
							tooltip: PSAFS.i18n.text.component.protocol.carModelListDialog.CarModelListDialog.column.tooltip.CARUTILIZATIONCODE,
							metadata: metaData.carUtilizationCode,
							width: 120,
							cellTooltip: true
						})
					]
				}  //columns end
			},
		]
	}
});