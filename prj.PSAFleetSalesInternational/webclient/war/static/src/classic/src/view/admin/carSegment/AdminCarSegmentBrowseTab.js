/**
 * Admin CarSegment BrowseTab
 *
 * @author Marek Svoboda
 * @since 19-03-2021
 */
Ext.define('PSAFS.view.admin.carSegment.AdminCarSegmentBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsAdminCarSegmentBrowseTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel',
		'PSAFS.view.admin.carSegment.AdminCarSegmentBrowseTabController',
		'PSAFS.view.admin.carSegment.AdminCarSegmentBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.admin.carSegment.AdminCarSegmentDetailDialog'
	],

	viewModel: { type: 'psafsAdminCarSegmentBrowseTabViewModel' },
	controller: 'psafsAdminCarSegmentBrowseTabController',

	title: PSAFS.i18n.text.admin.carSegment.tab.CAR_SEGMENTS_TITLE,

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
			xtype: 'psafsAdminCarSegmentDetailDialog',
			lazyConfigName: 'carSegmentDetailDialog'
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'addSegmentDialog',
			width: 400,
			height: 150,
			title: PSAFS.i18n.text.admin.carSegment.tab.addDialog.ADD_CAR_SEGMENTS_TITLE,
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
						handler: 'onAddSegmentDialogOk',
						formBind: true,
						modeBehavior: null
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onAddSegmentDialogClose',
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
							store: '{addSegmentComboStore}',
							selection: '{selectedCarSegment}'
						},
					}
				]
			}
		}
	],

	tbar: [
		PSAFS.component.Button.createButtonNew({
			handler: 'onAddSegment',
			text: PSAFS.i18n.text.admin.carSegment.tab.header.button.ADD_SEGMENT_TEXT,
			modeBehavior: null,
			bind: {
				permissionLevel: '{carSegmentConfigurationCreationPermissionLevel}'
			}
		}),

		PSAFS.component.Button.createButtonNew({
			handler: 'onCreateNewSegment',
			text: PSAFS.i18n.text.admin.carSegment.tab.header.button.CREATE_NEW_SEGMENT_TEXT,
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
				permissionLevel: '{carSegmentConfigurationCopyingPermissionLevel}'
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
			xtype: 'bcPrimitiveValueCombobox',
			fieldLabel: PSAFS.i18n.text.admin.carSegment.tab.header.field.YEAR_LABEL,
			metadata: PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel.metadata.year,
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
			labelWidth: 70,
			width: 140
		}
	],

	items: [
		{
			xtype: 'bcGridPanel',
			reference: 'carSegmentGrid',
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
				const m = PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.carSegment.tab.grid.column.CAR_SEGMENT_CODE_LABEL,
						metadata: m.carSegmentCode,
						width: 250,
						menuDisabled: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.carSegment.tab.grid.column.CAR_SEGMENT_NAME_LABEL,
						metadata: m.carSegmentName,
						width: 250,
						menuDisabled: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.carSegment.tab.grid.column.CARUTILIZATIONTYPE,
						metadata: m.carUtilizationType,
						width: 250,
						menuDisabled: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.carSegment.tab.grid.column.MARKETCARSEGMENTDESCRIPTION,
						metadata: m.marketCarSegmentDescription,
						width: 250,
						menuDisabled: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.carSegment.tab.grid.column.MARKETCARMODELS,
						metadata: m.marketCarModels,
						width: 400,
						menuDisabled: true
					})
				]
			}
		}
	]

});