/**
 * Retail-Forecasting - Limits/Ziele detailtab
 *
 * @author jakub.moravec
 * @since 11.11.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingLimitsZielelTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmRetailForecastingLimitsZieleTab',

	requires: [
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.tree.Column',
		'HDSM.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.component.tree.TreePanel',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.LimitZielItemOTOModel',
		'HDSM.modelGen.retailforecast.RFLimitAndZielParamsOTOModel',
		'HDSM.view.retailforecasting.RetailForecastingLimitsZieleTabController',
		'HDSM.view.retailforecasting.RetailForecastingLimitsZieleTabViewModel'
	],

	controller: 'hdsmRetailForecastingLimitsZieleTabController',
	viewModel: {
		type: 'hdsmRetailForecastingLimitsZieleTabViewModel'
	},

	title: HDSM.i18n.text.FORECASTING_KANALE,

	defaultButtons: null,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},

	bbar: [
		'->',
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: null,
			bind: {
				disabled: '{limitModifyBehavior.disabled}',
				hidden: '{limitModifyBehavior.hidden}'
			}
		}),
		BC.component.Button.createButtonSave({ handler: 'onSave' }),
		BC.component.Button.createButtonCancel({ handler: 'onCancel' }),
		BC.component.Button.createButtonRefresh({
			handler: 'onRefreshButtonClick',
			modeBehavior: null,
			bind: {
				hidden: '{forecastRefreshBehavior.hidden}',
				disabled: '{forecastRefreshBehavior.disabled}'
			}
		}),
		BC.component.Button.createButtonClose({ handler: 'onClose' })
	],

	listeners: {
		render: 'onRender'
	},

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'filterData',
		bodyStyle: 'background: white',
		layout: 'hbox',
		defaults: {
			labelWidth: 50,
			labelStyle: 'vertical-align: middle;',
			editable: false,
		},
		items: [{
			xtype: 'bcPrimitiveValueCombobox',
			fieldLabel: HDSM.i18n.text.JAHR,
			metadata: HDSM.modelGen.retailforecast.RFLimitAndZielParamsOTOModel.metadata.jahr,
			autoLoadOnValue: true,
			labelWidth: 50,
			margin: '0 30 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForViewOnly,
			bind: {
				store: '{yearStore}'
			},
			listeners: {
				change: 'onYearChange'
			}
		}, {
			xtype: 'bcLocalizedEnumCombo',
			fieldLabel: HDSM.i18n.text.MONAT,
			enumName: HDSM.EnumMetadata.system.Monat.systemName,
			metadata: HDSM.modelGen.retailforecast.RFLimitAndZielParamsOTOModel.metadata.monat,
			margin: '0 20 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForViewOnly,
		},
			HDSM.component.Button.createButtonSave({
				text: BC.i18n.text.common.btn.applyFilter.LABEL,
				iconCls: 'icon-applyfilter',
				modeBehavior: null,
				disabled: true,
				handler: 'onRefresh',
				bind: {
					disabled: '{filterAnwendenBtnDisabled}'
				}
			}),
			HDSM.component.Button.createButton({
				text: 'Export',
				margin: '0 0 0 20',
				iconCls: 'icon-button-report',
				modeBehavior: null,
				handler: 'onExportClick',
				bind: {
					disabled: '{filterAnwendenBtnDisabled}'
				}
			})]
	}, {
		xtype: 'hdsmTreePanel',
		rootVisible: false,
		rowLines: true,
		columnLines: true,
		enableColumnMove: false,
		enableColumnHide: false,
		enableColumnResize: false,
		bind: {
			store: '{limitsZieleStore}'
		},
		cls: 'hdm-grid-rowHeight forecasting-editor bc-cell-editing',
		flex: 1,
		plugins: {
			ptype: 'bcCellEditingPlugin',
			clicksToEdit: 1,
			listeners: {
				beforeedit: 'onBeforeHrEdit',
				edit: 'onHrEdit'
			}
		},
		viewConfig: {
			getRowClass: function (rec) {
				const data = rec.getData();
				switch (data.limitZielMark) {
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.GESAMT.name:
						return 'root-level-row';
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.REGION.name:
						return 'region-level-row';
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name:
						return 'district-level-row';
					default:
						return '';
				}
			}
		},
		columns: function () {
			const itemOTO = HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata,
				getCol = function (config) {
					config.sortable = false;
					config.style = 'text-align: center; background:#f6f3f2;';
					config.cls = 'hdsm-forecastingColumn';
					config.width = config.width || 77;
					return BC.utils.ClassicGridUtils.getColumnByType(config);
				};

			return {
				defaults: {
					style: 'background:#f6f3f2;',
					cls: 'hdsm-forecastingColumn'
				},
				items: [{
					xtype: 'treecolumn',
					sortable: false,
					locked: true,
					width: 280,
					dataIndex: itemOTO.name.name
				}, {
					sortable: false,
					locked: true,
					width: 25,
					dataIndex: itemOTO.name.name,
					renderer: 'onIconColumnRender',
					listeners: {
						click: 'onIconColumnClick'
					}
				}, {
					text: HDSM.i18n.text.ZIELE,
					columns: [
						getCol({
							text: HDSM.i18n.text.DISTRIKT + ' ' + HDSM.i18n.text.ZIEL,
							metadata: itemOTO.distriktZiel,
							editor: {
								xtype: 'bcNumberField',
								listeners: {
									select: 'onDistrictSelect'
								}
							},
							renderer: 'onDistrictRender'
						}),
						getCol({
							text: HDSM.i18n.text.HANDLER + ' ' + HDSM.i18n.text.ZIEL,
							metadata: itemOTO.haendlerZiel
						})
					]
				}]
			};
		}
	}]
});
