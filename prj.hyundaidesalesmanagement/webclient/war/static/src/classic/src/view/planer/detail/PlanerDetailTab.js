/**
 * planer detail tab
 *
 * @author Ladislav Solana
 * @since 4.2.2019
 */
Ext.define('HDSM.view.planer.detail.PlanerDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmPlanerDetailTab',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.button.Button',
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'HDSM.i18n',
		'HDSM.component.Button',
		'HDSM.view.planer.detail.PlanerDetailTabController',
		'HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel'
	],

	uses: [
		'HDSM.view.planer.detail.PlanerColorMenu',
		'HDSM.view.planer.detail.PlanerJvzEinstufungDialog',
		'HDSM.view.planer.detail.PlanerJvzEinstufungHistorieDialog',
		'HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialog'
	],

	controller: 'hdsmPlanerDetailTabController',

	listeners: {
		render: 'onRender',
	},
	config: {
		planerType: null,
		preselectedJahr: null
	},
	title: null,
	cls: 'header-menu-detail',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	/**
	 * @private
	 */
	planerJvzEinstufungDialog: null,

	getPlanerJvzEinstufungDialog() {
		if (!this.planerJvzEinstufungDialog || this.planerJvzEinstufungDialog.isDestroyed) {
			this.planerJvzEinstufungDialog = this.add(this.planerJvzEinstufungDialogConfig);
		}
		return this.planerJvzEinstufungDialog;
	},
	/**
	 * @private
	 */
	planerJvzEinstufungDialogConfig: { xtype: 'hdsmPlanerJvzEinstufungDialog' },

	/**
	 * @private
	 */
	planerJvzEinstufungHistorieDialog: null,

	getPlanerJvzEinstufungHistorieDialog() {
		if (!this.planerJvzEinstufungHistorieDialog || this.planerJvzEinstufungHistorieDialog.isDestroyed) {
			this.planerJvzEinstufungHistorieDialog = this.add(this.planerJvzEinstufungHistorieDialogConfig);
		}
		return this.planerJvzEinstufungHistorieDialog;
	},
	/**
	 * @private
	 */
	planerJvzEinstufungHistorieDialogConfig: { xtype: 'hdsmPlanerJvzEinstufungHistorieDialog' },

	/**
	 * @private
	 */
	planerAusnahmegenehmigungDialog: null,

	getPlanerAusnahmegenehmigungDialog() {
		if (!this.planerAusnahmegenehmigungDialog || this.planerAusnahmegenehmigungDialog.isDestroyed) {
			this.planerAusnahmegenehmigungDialog = this.add(this.planerJAusnahmegenehmigungDialogConfig);
		}
		return this.planerAusnahmegenehmigungDialog;
	},
	/**
	 * @private
	 */
	planerJAusnahmegenehmigungDialogConfig: { xtype: 'hdsmPlanerAusnahmegenehmigungDialog' },
	bbar: [
		'->',
		HDSM.component.Button.createButtonNew({
			width: 200,
			text: HDSM.i18n.text.lw.field.label.AUSNAHMEGENEHMIGUNG,
			handler: 'onClickAusnahmegenehmigung',
			bind: {
				behavior: '{ausnahmegenehmigungButtonBehavior}',
			}
		})
	],

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'haendlerHeaderData',
		layout: 'hbox',
		defaults: {
			xtype: 'container',
			layout: 'vbox',
			margin: '0 10 0 0',
		},
		items: [
			{
				width: 300,
				items: [
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 100,
								fieldLabel: HDSM.i18n.text.lw.field.label.HAENDLER,
								defaultBindProperty: null,
								bind: {
									value: '{haendlerText}',
									tooltip: '{haendlerText}'
								}
							}
						]
					},
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 100,
								fieldLabel: HDSM.i18n.text.lw.field.label.HAENDLERGRUPPE,
								defaultBindProperty: null,
								bind: {
									value: '{haendlerGrpText}',
									tooltip: '{haendlerGrpText}'
								}
							}
						]
					},
					{
						layout: 'hbox',
						height: 20,
						hidden: true,
						bind: {
							hidden: '{hauptPoolingHdlHidden}'
						},
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 100,
								fieldLabel: HDSM.i18n.text.POOLINGGRUPPE,
								defaultBindProperty: null,
								bind: {
									value: '{haendlerPoolingGrpText}',
									tooltip: '{haendlerPoolingGrpText}'
								}
							}
						]
					}
				]
			},
			{
				defaults: {
					xtype: 'bcDisplayField',
				},
				width: 220,
				items: [
					{
						xtype: 'container',
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						defaults: {
							xtype: 'bcDisplayField',

						},
						hidden: true,
						bind: {
							hidden: '{!isHdlGruppeHidden}',
						},
						items: [
							{
								cls: 'planer-fa-icons',
								value: '<i class="fa fa-user" ></i>',
								hidden: true,
								bind: {
									hidden: '{!isHdlGruppeHidden}',
									tooltip: HDSM.i18n.text.text.lw.field.label.MESSUNG_FUER_STANDORT_TOOLTIP
										+ '<br /> {haendlerInfoSingle}'
								},
								excludeForm: true
							},
							{
								value: HDSM.i18n.text.lw.field.label.MESSUNG_FUER_EINZELSTANDORT,
								hidden: true,
								bind: {
									hidden: '{!isHdlGruppeHidden}',
									tooltip: HDSM.i18n.text.text.lw.field.label.MESSUNG_FUER_STANDORT_TOOLTIP
										+ '<br /> {haendlerInfoSingle}'
								},
								excludeForm: true
							}
						]
					},
					{
						xtype: 'container',
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						hidden: true,
						bind: {
							hidden: '{isHdlGruppeHidden}',
						},
						defaults: {
							xtype: 'bcDisplayField',
						},
						items: [
							{
								cls: 'planer-fa-icons',
								value: '<i class="fa fa-users" ></i>',
								hidden: true,
								bind: {
									hidden: '{isHdlGruppeHidden}',
									tooltip: HDSM.i18n.text.text.lw.field.label.MESSUNG_FUER_HAENDLERGRUPPE_TOOLTIP
										+ '<br /> {haendlerInfoGruppe}'
								},
								excludeForm: true
							},
							{
								value: HDSM.i18n.text.lw.field.label.MESSUNG_FUER_HAENDLERGRUPPE,
								hidden: true,
								bind: {
									hidden: '{isHdlGruppeHidden}',
									tooltip: HDSM.i18n.text.text.lw.field.label.MESSUNG_FUER_HAENDLERGRUPPE_TOOLTIP
										+ '<br /> {haendlerInfoGruppe}'
								},
								excludeForm: true
							}
						]
					},
					{
						xtype: 'container',
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						items: [
							{

								xtype: 'bcDisplayField',
								fieldBodyCls: 'elektro-negative',
								hidden: true,
								bind: {
									hidden: '{hiddenElektro}',
									tooltip: '{elektroTooltip}'
								},
								excludeForm: true
							},
							{

								xtype: 'bcDisplayField',
								fieldBodyCls: 'elektro-positive',
								hidden: true,
								bind: {
									hidden: '{!hiddenElektro}',
									tooltip: '{elektroTooltip}'
								},
								excludeForm: true
							},
							{
								xtype: 'bcDisplayField',
								margin: '0 0 0 5',
								bind: {
									value: '{elektroText}',
									tooltip: '{elektroTooltip}'
								},
								excludeForm: true
							}
						]
					},
					{
						xtype: 'container',
						layout: 'hbox',
						height: 20,
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 60,
								fieldLabel: HDSM.i18n.text.lw.field.label.DISTRIKT,
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.distriktCode

							}
						]
					},
				]
			},
			{
				width: 240,
				items: [
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						defaults: {
							labelWidth: 125
						},
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: HDSM.i18n.text.lw.field.label.JVZ,
								excludeForm: true
							},
							{
								xtype: 'bcDisplayField',
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvz
							}
						]
					},
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						defaults: {
							labelWidth: 125
						},
						items:
							[
								{
									xtype: 'bcDisplayField',
									bind: {
										fieldLabel: '{jvzEinstufungLabel}'
									},
									excludeForm: true
								},
								{
									xtype: 'bcDisplayField',
									bind: {
										value: '{jvzEinstufungValue}'
									},
									margin: '0 10 0 0',
									excludeForm: true
								},
								{
									xtype: 'button',
									margin: '-2 10 0 0',
									iconCls: 'fa fa-pencil',
									cls: 'icon-jvz',
									tooltip: HDSM.i18n.text.lw.field.label.JVZ_EINSTUFUNG_AENDERN,
									listeners: {
										click: 'onClickJVZ'
									},
									bind: {
										behavior: '{jvzBehavior}'
									},
								},
								{
									xtype: 'button',
									margin: '-2 0 0 0',
									iconCls: 'fa fa-eye',
									cls: 'icon-jvz',
									tooltip: HDSM.i18n.text.lw.field.label.JVZ_EINSTUFUNG_HISTORIE_ANZEIGEN,
									listeners: {
										click: 'onClickHistorie'
									},
									bind: {
										behavior: '{jvzHistorieBehavior}'
									}
								}
							]
					},
					{
						layout: 'hbox',
						height: 20,
						hidden: true,
						bind: {
							hidden: '{hauptPoolingHdlHidden}'
						},
						defaults: {
							labelWidth: 125
						},
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: HDSM.i18n.text.JVZ_POOLING,
								excludeForm: true
							},
							{
								xtype: 'bcDisplayField',
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzPooling
							}
						]
					}
				]
			},
			{
				items: [
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						defaults: {
							labelWidth: 125
						},
						padding: '0 0 0 10',
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: HDSM.i18n.text.lw.field.label.PLANUNGSJAHR,
								excludeForm: true
							},
							{
								xtype: 'bcComboBox',
								width: 80,
								cls: 'header-menu-detail-combo-box',
								defaultBindProperty: null,
								displayField: 'id',
								queryMode: 'local',
								forceSelection: true,
								editable: false,
								bind: {
									store: '{jahreStore}',
									value: '{jahr}'
								},
								listeners: {
									select: 'onRefresh'
								}
							}]
					},
					{
						xtype: 'hdsmPlanerColorMenu'
					}
				]
			}
		]
	}
	]
});
