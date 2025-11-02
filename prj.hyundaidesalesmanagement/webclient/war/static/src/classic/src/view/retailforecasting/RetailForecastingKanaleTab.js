/**
 * Retail-Forecasting - Kanale tab
 *
 * @author jakub.moravec
 * @since 019.10.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingKanaleTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmRetailForecastingKanaleTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.VertriebKanalFilterDataOTOModel',
		'HDSM.view.retailforecasting.RetailForecastingKanaleTabController',
		'HDSM.view.retailforecasting.RetailForecastingKanaleTabViewModel'
	],

	controller: 'hdsmRetailForecastingKanaleTabController',
	viewModel: {
		type: 'hdsmRetailForecastingKanaleTabViewModel'
	},

	title: HDSM.i18n.text.FORECASTING_KANALE1,

	defaultButtons: null,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},

	lazyItems: [{
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'kanaleKopierenDialog',
		title: HDSM.i18n.text.KANALE_KOPIEREN_TITLE,
		constrain: true,
		modal: true,
		form: {
			items: [
				{
					xtype: 'bcDisplayField',
					width: 450,
					isTextNoWrap: false,
					value: HDSM.i18n.text.KANALE_KOPIEREN_DIALOG,
				}, {
					xtype: 'bcDisplayField',
					cls: 'header-menu-detail',
					fieldLabel: HDSM.i18n.text.JAHR,
					bind: {
						value: '{filterData.year}'
					}
				}, {
					xtype: 'bcLocalizedEnumCombo',
					cls: 'header-menu-detail',
					fieldLabel: HDSM.i18n.text.MONAT,
					// enumName: HDSM.EnumMetadata.system.Monat.systemName,
					queryCaching: false,
					allowBlank: false,
					margin: '0 20 0 0',
					bind: {
						store: '{monatKopierenComboStore}',
						selection: '{monatDialogValue}'
					}
				}, {
					xtype: 'bcCheckBox',
					fieldLabel: HDSM.i18n.text.STANDARD,
					margin: '5 20 0 0',
					height: 20,
					bind: {
						value: '{copyStandard}'
					}
				}, {
					xtype: 'bcCheckBox',
					fieldLabel: HDSM.i18n.text.OPTIONAL,
					margin: '5 20 0 0',
					height: 20,
					bind: {
						value: '{copyOptional}'
					}
				}, {
					xtype: 'bcCheckBox',
					fieldLabel: HDSM.i18n.text.UBERSCHREIBEN,
					margin: '25 20 0 0',
					height: 20,
					bind: {
						value: '{override}'
					}
				}
			],
			buttons: [
				'->',
				BC.component.Button.createButtonSave({
					text: HDSM.i18n.text.KOPIEREN,
					ui: 'rfButton',
					modeBehavior: null,
					handler: 'onKanaleKopierenDialogSave',
					formBind: true
				}),
				BC.component.Button.createButtonCancel({
					ui: 'rfButton',
					modeBehavior: null,
					handler: 'onKanaleKopierenDialogCancel'
				})
			]
		}
	}, {
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'deleteDialog',
		title: HDSM.i18n.text.AUSGEWAHLTEN_KANAL_LOSCHEN,
		constrain: true,
		modal: true,
		form: {
			items: [
				{
					xtype: 'bcDisplayField',
					isTextNoWrap: false,
					width: 300,
					bind: {
						value: '{kanalName}'
					}
				}
			],
			buttons: [
				'->',
				BC.component.Button.createButtonSave({
					text: BC.i18n.text.common.item.trueText.TEXT,
					ui: 'rfButton',
					behavior: null,
					handler: 'onDeleteDialogSave'
				}),
				BC.component.Button.createButtonCancel({
					text: BC.i18n.text.common.item.falseText.TEXT,
					ui: 'rfButton',
					behavior: null,
					handler: 'onDeleteDialogCancel'
				})
			]
		}
	}],

	bbar: [
		'->',
		HDSM.component.Button.createButton({
			handler: 'onKanaleKopieren',
			text: HDSM.i18n.text.KANALE_KOPIEREN,
			bind: {
				hidden: '{vertriebKanalCopierenBehavior.hidden}',
				disabled: '{vertriebKanalCopierenBehavior.disabled}'
			}
		}),

		HDSM.component.Button.createButtonGridUp({
			modeBehavior: undefined,
			hidden: true,
			handler: 'onRecordUp',
			bind: {
				disabled: '{btnUpBehavior.disabled}',
				hidden: '{btnUpBehavior.hidden}'
			}
		}),
		HDSM.component.Button.createButtonGridDown({
			modeBehavior: undefined,
			hidden: true,
			handler: 'onRecordDown',
			bind: {
				disabled: '{btnDownBehavior.disabled}',
				hidden: '{btnDownBehavior.hidden}'
			}
		}),
		BC.component.Button.createButtonDelete({
			modeBehavior: undefined,
			hidden: true,
			handler: 'onDeleteRecord',
			bind: {
				disabled: '{!selectedKanaleRecord}',
				hidden: '{btnHidden}'
			}
		}),
		BC.component.Button.createButtonNew({
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			handler: 'onNewRecord'
		}),


		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: null,
			bind: {
				hidden: '{vertriebKanalBearbeitenBehavior.hidden}',
				disabled: '{vertriebKanalBearbeitenBehavior.disabled}'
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
			labelWidth: 55,
			labelStyle: 'vertical-align: middle;',
			editable: false,
		},
		items: [{
			xtype: 'bcPrimitiveValueCombobox',
			fieldLabel: HDSM.i18n.text.JAHR,
			metadata: HDSM.modelGen.retailforecast.VertriebKanalFilterDataOTOModel.metadata.year,
			autoLoadOnValue: true,
			margin: '0 20 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForViewOnly,
			bind: {
				store: '{jahrComboStore}',
			},
			listeners: {
				change: 'onYearChange'
			}
		}, {
			xtype: 'bcLocalizedEnumCombo',
			fieldLabel: HDSM.i18n.text.MONAT,
			enumName: HDSM.EnumMetadata.system.Monat.systemName,
			metadata: HDSM.modelGen.retailforecast.VertriebKanalFilterDataOTOModel.metadata.monat,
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
			})]
	}, {
		xtype: 'bcGridPanel',
		flex: 1,
		sortable: false,
		plugins: {
			ptype: 'bcCellEditingPlugin',
			/**
			 * @inheritDoc
			 */
			getObjectRecordValue: function (recordValue, editorValue) {
				if (editorValue === HDSM.EnumMetadata.retailforecast.VertriebKanalTyp.constants.STANDARD.name ||
				editorValue === HDSM.EnumMetadata.retailforecast.VertriebKanalTyp.constants.OPTIONAL.name) {
					var text;
					switch (editorValue) {
						case HDSM.EnumMetadata.retailforecast.VertriebKanalTyp.constants.STANDARD.name:
							text = 'Standard';
							break;
						case HDSM.EnumMetadata.retailforecast.VertriebKanalTyp.constants.OPTIONAL.name:
							text = 'Optional';
							break;
					}
					return { id: editorValue, text: text };
				}
				return editorValue;
			},
			clicksToEdit: 1,
			listeners: {
				beforeedit: 'onBeforeKanaleEdit',
			}
		},
		bind: {
			store: '{kanaleStore}',
			selection: '{selectedKanaleRecord}'
		},
		maxWidth: 1898,
		cls: 'hdm-grid-rowHeight rf-kanale-editable-cell',
		columns: function () {
			return HDSM.view.retailforecasting.RetailForecastingKanaleTab.getColumns();
		}
	}]
});

HDSM.view.retailforecasting.RetailForecastingKanaleTab.getColumns = function () {
	var getCol = BC.utils.ClassicGridUtils.getColumnByType,
		itemOTO = HDSM.modelGen.retailforecast.VertriebKanalItemOTOModel.metadata;

	return [
		getCol({
			text: HDSM.i18n.text.NAME,
			width: 300,
			metadata: itemOTO.name,
			editor: {
				xtype: 'bcTextField',
				metadata: itemOTO.name,
				allowBlank: false,
				bindOn: 'both',
				listeners: {
					select: 'onKanaleSelect'
				}
			},
			renderer: 'onKanaleRender'
		}),
		getCol({
			text: HDSM.i18n.text.TYP,
			width: 80,
			metadata: itemOTO.typ,
			editor: {
				xtype: 'bcLocalizedEnumCombo',
				enumName: HDSM.EnumMetadata.retailforecast.VertriebKanalTyp.systemName,
				editable: false,
				allowBlank: false,
				defaultBindProperty: 'selection'
			},
			renderer: 'onKanaleRender'
		}),
		getCol({
			text: HDSM.i18n.text.MODELLE1,
			width: 800,
			metadata: itemOTO.modellSetIdList,
			editor: {
				xtype: 'tagfield',
				metadata: itemOTO.modellSetIdList,
				queryMode: 'local',
				bind: {
					store: '{modellSearchStore}'
				},
				listConfig: {
					minWidth: 800,
					loadingText: BC.i18n.text.common.msg.wait.TEXT,
				},
				bindOn: 'both',
				filterPickList: true,
				displayField: HDSM.modelGen.common.CommonLongAndStringOTOModel.metadata.text.name,
				valueField: HDSM.modelGen.common.CommonLongAndStringOTOModel.metadata.id.name
			},
			renderer: 'onKanaleRender'
		}),
		getCol({
			text: HDSM.i18n.text.TOOLTIP,
			width: 400,
			metadata: itemOTO.beschreibung,
			editor: {
				xtype: 'bcTextArea',
				metadata: itemOTO.beschreibung,
				listeners: {
					select: 'onKanaleSelect'
				}
			},
			renderer: 'onKanaleRender'
		})
	];
};
