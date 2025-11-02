/**
 * Demonstrates usage of a table layout.
 */
Ext.define('HDSM.view.admin.test.Table', {
	extend: 'Ext.panel.Panel',
	alias: 'widget.hdsmTable',
	requires: [
		'Ext.ux.Gauge',
		'Ext.form.field.Display',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox'
	],

	title: 'Monitor VolumeBonus - 2019',

	viewModel: {
		data: {
			valuePrg: 30.00
		}
	},

	defaults: {
		bodyPadding: '5 5',
		border: false,
		bodyStyle: ""
	},

	layout: {
		type: 'vbox'
	},
	items: [
		{
			//top menu
			//flex: 1,
			layout: {
				type: 'hbox',
				align: 'stretch',
				pack: 'start',
			},
			items: [
				//left menu
				{
					width: 150,
					layout: {
						type: 'vbox'
					},
					bodyStyle: "font-weight: bold !important; background-color: #EDEDDC; padding: 5px;",
					title: '&nbsp;',
					items: [
						// {
						// 	xtype: 'displayfield',
						// 	value: ''
						// },
						{
							xtype: 'displayfield',
							value: 'Ziel'
						}
						, {
							xtype: 'displayfield',
							value: 'Ist'
						}
						, {
							xtype: 'displayfield',
							value: 'Zielrereichung'
						}
						, {
							xtype: 'displayfield',
							value: 'BonusSatz'
						}
						, {
							xtype: 'displayfield',
							value: 'HEP'
						}
						, {
							xtype: 'displayfield',
							value: 'Bonus je KFZ'
						}
						, {
							xtype: 'displayfield',
							value: 'Fakturiert'
						}
						, {
							xtype: 'displayfield',
							value: 'Hep gesamt'
						}
						, {
							xtype: 'displayfield',
							value: 'Bonuserreicht'
						}
					]
				},
				//quartal1
				{
					//flex: 1,
					width: 220,
					title: 'Quartal1 (Abschlag)',
					layout: {
						type: 'vbox'
					},
					bodyStyle: "background-color: #F8A693; margin-left: 5px; padding: 5px;",
					items: [
						// {
						// 	xtype: 'displayfield',
						// 	value: 'Quartal1 (Abschlag)'
						// },
						{
							xtype: 'displayfield',
							value: '120'
						}
						, {
							xtype: 'displayfield',
							value: '120'
						}
						, {
							xtype: 'progressbarwidget',
							textTpl: [
								'{percent:decimal("0.00")}%'
							],
							// 1,
							bind: '{1.00}',
							width: 205,
							margin: '1 0 0 0 '

						}
						, {
							xtype: 'progressbarwidget',
							textTpl: [
								'{percent:decimal("0.00")}%'
							],
							//flex: 1,
							bind: '{0.2650}',
							width: 205
						}
						, {
							xtype: 'displayfield',
							value: '7.528,80€',
							margin: '10 0 0 0 ',
						}
						, {
							xtype: 'displayfield',
							value: '596.12€',
							margin: '10 0 0 0 '
						}
						, {
							xtype: 'displayfield',
							value: '86 EH',
							margin: '10 0 0 0 '
						}
						, {
							xtype: 'displayfield',
							value: '1.168.417,50 €',
							margin: '10 0 0 0 '
						}
						, {
							xtype: 'displayfield',
							value: '30.963,64 €',
							margin: '10 0 0 0 '
						}
					]
				},
				//quartal 2
				{
					title: 'Quartal2 (Abschlag)',
					//flex: 1,
					layout: {
						type: 'hbox'
					},
					bodyStyle: "background-color: #ADF8BD; margin-left: 5px; padding: 5px;",
					items: [
						{
							//flex: 1,
							width: 220,
							layout: {
								type: 'vbox'
							},
							bodyStyle: "background-color: #ADF8BD;",
							items: [
								// {
								// 	xtype: 'displayfield',
								// 	value: 'Quartal2 (Abschlag)'
								// },
								{
									xtype: 'displayfield',
									value: '120'
								}
								, {
									xtype: 'displayfield',
									value: '120'
								}
								, {
									xtype: 'progressbarwidget',
									textTpl: [
										'{percent:decimal("0.00")}%'
									],
									//flex: 1,
									bind: '{1.00}',
									width: 190,
									margin: '1 0 0 0 '

								}
								, {
									xtype: 'progressbarwidget',
									textTpl: [
										'{percent:decimal("0.00")}%'
									],
									//flex: 1,
									bind: '{0.2650}',
									width: 190
								}
								, {
									xtype: 'displayfield',
									value: '7.528,80€',
									margin: '10 0 0 0 ',
								}
								, {
									xtype: 'displayfield',
									value: '596.12€',
									margin: '10 0 0 0 '
								}
								, {
									xtype: 'displayfield',
									value: '86 EH',
									margin: '10 0 0 0 '
								}
								, {
									xtype: 'displayfield',
									value: '1.168.417,50 €',
									margin: '10 0 0 0 '
								}
								, {
									xtype: 'displayfield',
									value: '30.963,64 €',
									margin: '10 0 0 0 '
								}
							]
						}
						,
						{
							//flex: 1,
							width: 200,
							layout: {
								type: 'hbox'
							},
							//collapsed: true,
							//collapsible: true,
							//ui: 'light',
							//hidden: false,
							margin: '0 20 0 20',
							bodyStyle: 'background-color: #F8A693; opacity: 0.9; padding: 2px 20px; border: 2px solid red !important; border-radius: 5px',
							items: [
								{
									//flex: 1,
									width: 100,
									layout: {
										type: 'vbox'
									},
									bodyStyle: "background-color: #F8A693;",
									items: [
										// {
										// 	xtype: 'displayfield',
										// 	value: ''
										// },
										{
											xtype: 'displayfield',
											value: '132'
										}
										, {
											xtype: 'displayfield',
											value: '+10'
										}
										, {
											xtype: 'displayfield',
											value: '110%'
										}
										, {
											xtype: 'displayfield',
											value: '2.70%'
										}
										, {
											xtype: 'displayfield',
											value: '14.387,80€'
										}
										, {
											xtype: 'displayfield',
											value: '388.12€'
										}
									]
								},
								{
									//flex: 1,
									width: 100,
									layout: {
										type: 'vbox'
									},
									bodyStyle: "background-color: #F8A693;",
									items: [
										// {
										// 	xtype: 'displayfield',
										// 	value: ''
										// },
										{
											xtype: 'displayfield',
											value: '144'
										}
										, {
											xtype: 'displayfield',
											value: '+22'
										}
										, {
											xtype: 'displayfield',
											value: '120%'
										}
										, {
											xtype: 'displayfield',
											value: '2.75%'
										}
										, {
											xtype: 'displayfield',
											value: '14.387.12 €'
										}
										, {
											xtype: 'displayfield',
											value: '395,45 €'
										}
									]
								},
							]
						}

					]
				}
			]
		}
		,
		{   //bottom menu
			html: 'panel 3',
			//flex: 2,
			layout: {
				type: 'hbox',
				align: 'stretch',
				pack: 'start',
			},
			items: [
				//left menu
				{
					title: '&nbsp;',
					width: 150,
					layout: {
						type: 'vbox'
					},
					bodyStyle: "font-weight: bold !important; background-color: #EDEDDC; padding: 5px;",
					items: [
						// {
						// 	xtype: 'displayfield',
						// 	value: ''
						// },
						 {
							xtype: 'displayfield',
							value: 'Ziel'
						}
						, {
							xtype: 'displayfield',
							value: 'Ist'
						}
						, {
							xtype: 'displayfield',
							value: 'Zielrereichung'
						}
						, {
							xtype: 'displayfield',
							value: 'BonusSatz'
						}
						, {
							xtype: 'displayfield',
							value: 'HEP'
						}
						, {
							xtype: 'displayfield',
							value: 'Bonus je KFZ'
						}
						, {
							xtype: 'displayfield',
							value: 'Fakturiert'
						}
						, {
							xtype: 'displayfield',
							value: 'Hep gesamt'
						}
						, {
							xtype: 'displayfield',
							value: 'Bonuserreicht'
						}
					]
				},
				//quartal3
				{
					title: 'Quartal3 (Abschlag)',
					//flex: 1,
					width: 220,
					layout: {
						type: 'vbox'
					},
					bodyStyle: "background-color: #CDCDCD; margin-left: 5px; padding: 5px;",
					items: [
						// {
						// 	xtype: 'displayfield',
						// 	value: 'Quartal3 (Abschlag)'
						// },
						{
							xtype: 'displayfield',
							value: '120'
						}
						, {
							xtype: 'displayfield',
							value: '120'
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
						, {
							xtype: 'displayfield',
							value: ' '
						}
					]
				},
				//gesamt
				{
					title: '2019 gesamt',
					//flex: 1,
					width: 220,
					layout: {
						type: 'vbox'
					},
					bodyStyle: "margin-left: 5px; padding: 5px; color:red;",
					items: [
						// {
						// 	xtype: 'displayfield',
						// 	value: '2019 gesamt'
						// },
						{
							xtype: 'displayfield',
							value: '440'
						}
						, {
							xtype: 'displayfield',
							value: '242'
						}
						, {
							xtype: 'progressbarwidget',
							textTpl: [
								'{percent:decimal("0.00")}%'
							],
							// 1,
							bind: '{0.55}',
							width: 210,
							margin: '1 0 0 0 '

						}
						, {
							xtype: 'displayfield',
							value: ''
						}
						, {
							xtype: 'displayfield',
							value: '14.008,80€',
							margin: '10 0 0 0 ',
						}
						, {
							xtype: 'displayfield',
							value: '',
							margin: '10 0 0 0 '
						}
						, {
							xtype: 'displayfield',
							value: '182 EH',
							margin: '10 0 0 0 '
						}
						, {
							xtype: 'displayfield',
							value: '2.549.951,58 €',
							margin: '10 0 0 0 '
						}
						, {
							xtype: 'displayfield',
							value: '',
							margin: '10 0 0 0 '
						}
					]
				}
			]
		}
	]

});

