/**
 * TOP VERKÄUFER 2020 competititon Information
 *
 * @author simon.kohout
 * @since 19.12.2020
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationC2020', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationC2020',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'SDSC.i18n'
	],

	viewModel: {
		data: {
			linkHidden: true
		}
	},

	layout: {
		type: 'hbox',
		align: 'fit'
	},

	title: 'TOP VERKÄUFER 2020',

	listeners: {
		painted: function () {
			var me = this;

			if (this.lookupViewModel().get('userSessionInfo.userActionPermissions.viewSaleRegistrationListPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				me.getViewModel().set('linkHidden', false);
				me.getViewModel().set('linkHtml',
					'<br> <span>' +
					BC.utils.LinkUtils.generateLink(
						SDSC.i18n.text.HIER_KANNST_DU_DIREKT_DEINE_VERKAUFE_MELDEN_,
						function () {
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName, true)
						}) + '</span>', 'test', true);
			}
		}
	},

	items: [
		{
			width: 280,
			cls: 'default-padding',
			items: [{
				cls: 'top-verkaufer-2020-image',
				width: 262,
				height: 385
			}]
		},
		{
			xtype: 'container',
			flex: 1,
			cls: 'top-verkaufer-2020-text, default-margin',
			items: [
				{
					cls: 'top-verkaufer-2020-text',
					html: '<span class ="text-dark-grey" style="font-size: 16px;">SEAT VERKÄUFERCLUB 2020 – HIER WIRD DEINE VERKAUFSLEISTUNG BELOHNT! </span>' + '<br>' + '<br>' +
						'Mach mehr aus deinen Verkäufen! Denn nur hier im SEAT VerkäuferClub erhältst du für deine gemeldeten Verkäufe die heiß begehrten Coins für die Slot ' +
						'Machine und Punkte für das Jahresranking der SEAT TOP Verkäufer 2020.  Du hast vom <span class ="text-dark-grey"> 01.01.2020 - 31.12.2020 </span>' +
						'Zeit, genügend Punkte zu sammeln, um dir die Auszeichnung TOP Verkäufer zu verdienen. ' +
						'Und mit den Coins kannst du an der monatlich neu gefüllten Slot Machine attraktive Preise gewinnen wie zum Beispiel SEAT Events, ' +
						'angesagte Sachpreise oder Shopping-Gutscheine. Eines ist sicher: jeder Verkauf zählt!' + '<br>' + '<br>' +
						'<span class ="text-dark-grey"> So wirst Du SEAT TOP Verkäufer 2020 </span>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2020-text',
					layout: {
						type: 'hbox',
						align: 'top'
					},
					flex: 1,
					items: [
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2020-text',
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden</span> <br>' +
								'TOP 100 (mit min. 2.500 Punkten)'
						},
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2020-text',
							html: '<span class ="text-dark-grey">Großkunden Agentur</span> <br>' +
								'TOP 10 (mit min. 5.000 Punkten)'
						}
					]
				},
				{
					cls: 'top-verkaufer-2020-text',
					html: '<br>' + '<span class ="text-dark-grey">Diese Meldungen zählen auf deinem Weg zum SEAT TOP Verkäufer 2020</span>' + '<br>' + '<br>' +
						'Verkäufe mit Kundenauftragsdatum vom 01.01.-31.12.2020 und Meldedatum im Club bis spätestens 08.01.2021.' + '<br>' + '<br>' +
						'<b> Diese Kundenkategorien zählen im Wettbewerb <b>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2020-text',
					layout: {
						type: 'hbox',
						align: 'middle'
					},
					flex: 1,
					items: [
						{
							style: {
								'border-right': '1px solid #a6a6a6',
								'margin-right': '25px'
							},
							cls: 'top-verkaufer-2020-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Private Einzelkunden </span>' + '<br>' +
								'PRIVAT' + '<br>' +
								'FSPRIVAT' + '<br>' +
								'SA8100' + '<br>' +
								'SA3000' + '<br>' +
								'SA7000' + '<br>' +
								'SERVICEP' + '<br> <br>' +
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden </span>' + '<br>' +
								'GK9000' + '<br> <br>' +
								'<span class ="text-dark-grey">Vorführwagen </span>' + '<br>' +
								'DEMOCAR' + '<br>' +
								'HDLAKTIO' + '<br>' +
								'HDLFLAT' + '<br>' +
								'EASYO' + '</div>'
						},
						{
							cls: 'top-verkaufer-2020-text',
							style: {
								top: '-37px'
							},
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Großkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Großkunden Agentur </span>' + '<br>' +
								'AGKKONZERN' + '<br>' +
								'AGKTEST' + '<br>' +
								'AGKFAHRSCHULE' + '<br>' +
								'AGKTAXI' + '<br>' +
								'AGKPFLEGE' + '<br>' +
								'AGKBEHOERDE' + '<br>' +
								'AGKDIPLOMAT' + '<br>' +
								'AGKRETTUNG' + '<br> <br>' +
								'<span class ="text-dark-grey"> Gewerbliche Einzelkunden </span>' + '<br>' +
								'SERVICEP' + '<br>' +
								'GK9000' + '<br>'
								+ '</div>'
						}
					]
				},
				{
					hidden: true,
					encodeHtml: false,
					bind: {
						hidden: '{linkHidden}',
						html: '{linkHtml}'
					},
					cls: 'top-verkaufer-2020-text'
				}
			]
		}
	]
});
