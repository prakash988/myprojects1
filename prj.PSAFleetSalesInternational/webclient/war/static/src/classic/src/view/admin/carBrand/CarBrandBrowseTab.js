/**
 * Car Brand Browse Tab
 *
 * @author Vivek.gn
 * @since 09-04-2021
 */
Ext.define('PSAFS.view.admin.carBrand.CarBrandBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCarBrandBrowseTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.grid.column.Widget',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel',
		'PSAFS.view.admin.carBrand.CarBrandBrowseTabController',
		'PSAFS.view.admin.carBrand.CarBrandBrowseTabViewModel',
		'PSAFS.view.admin.carBrand.CarBrandDetailDialog'
	],

	viewModel: { type: 'psafsCarBrandBrowseTabViewModel' },
	controller: 'psafsCarBrandBrowseTabController',

	title: PSAFS.i18n.text.admin.carBrand.carBrandBrowseTab.TAB_TITLE,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender'
	},

	scrollable: true,

	lazyItems: [
		{
			xtype: 'psafsCarBrandDetailDialog',
			lazyConfigName: 'carBrandDetailDialog'
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'addCarBrandDialog',
			width: 400,
			height: 150,
			title: PSAFS.i18n.text.admin.carBrand.carBrandBrowseTab.addCarBrandDialog.TITLE,
			closable: false,
			constrain: true,
			modal: true,
			resetOnShow: true,

			form: {
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonOk({
						handler: 'onAddCarBrandDialogOk',
						formBind: true,
						modeBehavior: null
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onAddCarBrandDialogClose',
						modeBehavior: null
					})
				],
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						forceSelection: true,
						editable: true,
						allowBlank: false,
						queryMode: 'local',
						bind: {
							store: '{addBrandComboStore}',
							selection: '{selectedCarBrand}'
						},
					}
				]
			}
		}
	],

	tbar: [
		PSAFS.component.Button.createButtonNew({
			handler: 'onAddCarBrand',
			text: PSAFS.i18n.text.admin.carBrand.carBrandBrowseTab.BUTTON_ADD_TEXT,
			modeBehavior: null,
			bind: {
				permissionLevel: '{carBrandConfigurationCreationPermissionLevel}'
			}
		}),

		PSAFS.component.Button.createButtonNew({
			handler: 'onCreateNewCarBrand',
			text: PSAFS.i18n.text.admin.carBrand.carBrandBrowseTab.BUTTON_CREATE_TEXT,
			modeBehavior: null,
			bind: {
				permissionLevel: '{carSegmentCreationPermissionLevel}'
			}
		}),

		PSAFS.component.Button.createButtonDetail({
			handler: 'onDetail',
			text: PSAFS.i18n.text.admin.carSegment.tab.header.button.DETAIL_TEXT,
			modeBehavior: null,
			bind: {
				disabled: '{!selectedRecord}'
			}
		}),

		PSAFS.component.Button.createButtonDelete({
			handler: 'onRemove',
			text: PSAFS.i18n.text.admin.carSegment.tab.header.button.REMOVE_TEXT,
			modeBehavior: null,
			bind: {
				behavior: '{deleteButtonBehavior}'
			}
		}),

		PSAFS.component.Button.createButtonCopy({
			handler: 'onCopyToNextYear',
			text: PSAFS.i18n.text.admin.carSegment.tab.header.button.COPY_TO_NEXT_YEAR_TEXT,
			tooltip: PSAFS.i18n.text.admin.carSegment.tab.header.button.COPY_TO_NEXT_YEAR_TOOLTIP,
			modeBehavior: null,
			bind: {
				permissionLevel: '{carBrandConfigurationCopyingPermissionLevel}'
			}
		}),

		PSAFS.component.Button.createButtonUp({
			handler: 'onUp',
			modeBehavior: null,
			bind: {
				permissionLevel: '{upButtonPermissionLevel}'
			}
		}),

		PSAFS.component.Button.createButtonDown({
			handler: 'onDown',
			modeBehavior: null,
			bind: {
				permissionLevel: '{downButtonPermissionLevel}'
			}
		}),
		{
			xtype: 'bcKeyValueCombo',
			fieldLabel: PSAFS.i18n.text.MARKET,
			metadata: PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel.metadata.year,
			forceSelection: true,
			queryCaching: false,
			listeners: {
				select: 'onMarketChanged'
			},
			bind: {
				store: '{marketComboStore}',
				value: '{selectedMarket}'
			},
			margin: '0 20 0 20',
			labelWidth: 70,
			width: 200
		},
		{
			xtype: 'bcPrimitiveValueCombobox',
			fieldLabel: PSAFS.i18n.text.admin.carSegment.tab.header.field.YEAR_LABEL,
			metadata: PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel.metadata.year,
			forceSelection: true,
			queryCaching: false,
			listeners: {
				select: 'onYearChanged'
			},
			bind: {
				store: '{yearComboStore}',
				value: '{selectedYear}'
			},
			margin: '0 0 0 20',
			labelWidth: 50,
			width: 140
		}
	],

	items: [
		{
			xtype: 'bcGridPanel',
			sortable: false,
			sortableColumns: false,
			enableColumnMove: false,
			enableColumnResize: false,
			border: true,

			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},

			listeners: {
				itemdblclick: 'onDetail'
			},

			columns: function () {
				const m = PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.carBrand.carBrandBrowseTab.column.carBrandCode.TEXT,
						metadata: m.carBrandCode,
						width: 250,
						menuDisabled: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.carBrand.carBrandBrowseTab.column.carBrandName.TEXT,
						metadata: m.carBrandName,
						width: 250,
						menuDisabled: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.carBrand.CarBrandBrowseTab.column.externalCarPoolCarBrandCode.DEFAULT_TEXT,
						bind:{
							text: '{externalCarPoolCarBrandCodeLabel}',
							hidden: '{isExternalCarBrandDataHidden}'
						},
						metadata: m.externalCarPoolCarBrandCode,
						width: 280,
						menuDisabled: true
					}),
					{
						xtype: 'widgetcolumn',
						formLine: true,
						width: 50,
						bind:{
							hidden: '{isExternalCarBrandDataHidden}'
						},
						widget: {
							xtype: 'container',
							bind: {
								hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
							},
							items: [
								PSAFS.component.Button.createButton({
									iconCls: 'fa fa-eye',
									tooltip: PSAFS.i18n.text.admin.carBrand.CarBrandBrowseTab.column.externalCarBrandDataView.CHANGE_CONFIGURATION,
									actionButtonName: 'externalCarBrandDataViewButton',
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1, // A small buffer is added so that record get added to the event
										click: 'onExternalCarBrandDataViewButtonClick'
									},
									bind: {
										permissionLevel: '{record.externalCarBrandDataViewingPermissionLevel}'
									}
								})
							]
						}
					}
				]
			}
		}
	]
});