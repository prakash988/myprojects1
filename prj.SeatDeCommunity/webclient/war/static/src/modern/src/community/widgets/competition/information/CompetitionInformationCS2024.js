/**
 * TOP VERKÄUFER 2024 SEAT competititon Information
 *
 * @author bretislav.kindl
 * @since 12.12.2023
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationCS2024', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationCS2024',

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

	title: 'TOP VERKÄUFER 2024 SEAT',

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
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName, true);
						}) + '</span>', 'test', true);
			}
		}
	},

	items: [
		{
			width: 280,
			cls: 'default-padding',
			items: [{
				cls: 'top-verkaufer-seat-2024-image',
				width: 262,
				height: 514
			}]
		},
		{
			xtype: 'container',
			flex: 1,
			cls: 'top-verkaufer-2024-text, default-margin',
			items: [
				{
					cls: 'top-verkaufer-2024-text',
					html: '<span class ="text-dark-grey" style="font-size: 16px;">VERKÄUFERCLUB 2024 – HIER WIRD DEINE VERKAUFSLEISTUNG BELOHNT</span>' + '<br><br>'  +
						'<b>Zeig, was du draufhast – Werde SEAT TOP Verkäufer:in 2024.</b>' + '<br>' + '<br>' +
						'Autos zu verkaufen ist nicht nur dein Job, sondern deine Leidenschaft, für die du ' +
						'jeden Tag brennst? Dann hast du gute Chancen, ganz weit zu kommen – bei ' +
						'unserem Wettbewerb SEAT TOP Verkäufer:in 2024. ' + '<br>' + '<br>' +
						'Sammele vom 01.01. bis zum 31.12.2024 Punkte für jeden deiner gemeldeten ' +
						'Kundenaufträge und werde am Ende eine:r der TOP 50 Verkäufer:innen ' +
						'Einzelkunden oder eine:r der TOP 10 Verkäufer:innen Großkunden.<br> <br>' +
						'<b>Daten</b><br> <br>'+
						'Wettbewerbszeitraum: Kundenaufträge vom 01.01. – 31.12.2024<br>' +
						'Meldung im VerkäuferClub bis 11.01.2025<br> <br>' +
						'<b>RegeIn</b><br> <br>'+
						'In den Wettbewerben zählen die Verkaufsmeldungen aller Carlines. Die ' +
						'Wertungspunkte ergeben sich aus der UPE. Pro volle 1.000 Euro netto gibt es 1 ' +
						'Punkt (z.B. UPE 37.220 Euro = 37 Punkte). Alle Teilnehmer:innen der Wettbewerbe ' +
						'sind aufgeteilt in jeweils 5 Wertungsgruppen. Davon 4 für Verkäufer:innen ' +
						'Einzelkunden. Verkäufer:innen Großkunden bilden eine eigene Gruppe. Die ' +
						'Gruppeneinteilung der Verkäufer:innen Einzelkunden orientiert sich an der SEAT ' +
						'Index-Einstufung des jeweiligen Autohauses gemäß Leistungsbonus.' +
						'<br> <br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2024-text',
					layout: {
						type: 'hbox',
						align: 'top'
					},
					flex: 1,
					items: [
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2024-text',
							html: '<span class ="text-dark-grey">SEAT</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Vk Einzelkunden</span>' + '<br>' +
								'Gruppe S – 8' + '<br>' +
								'Gruppe M1 – 18' + '<br>' +
								'Gruppe M2 – 16' + '<br>' +
								'Gruppe L – 8' + '<br> <br>' +
								'Vk GK – 10' + '<br>' +
								'</div>'
						}
					]
				},
				{
					cls: 'top-verkaufer-2024-text',
					html: '<br>' + '<b> Kundenkategorien <b>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2024-text',
					layout: {
						type: 'hbox'
					},
					flex: 1,
					items: [
						{
							xtype: 'component',
							style: {
								'border-right': '1px solid #a6a6a6',
								'margin-right': '25px'
							},
							cls: 'top-verkaufer-2024-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer:innen Einzelkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Private Einzelkunden </span>' + '<br>' +
								'PRIVAT' + '<br>' +
								'EKA_PRIVAT' + '<br>' +
								'SA1000' + '<br>' +
								'SA8100' + '<br>' +
								'SA3000' + '<br>' +
								'SA7000' + '<br>' +
								'EKA_SA1000' + '<br>' +
								'EKA_SA3000' + '<br>' +
								'EKA_SA7000' + '<br>' +
								'EKA_SA8100' + '<br>' +
								'EKA_ON_PRIVAT' + '<br> <br>' +
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden</span>' + '<br>' +
								'GK9000 (max. 5 Fahrzeuge pro Verkäufer:in und Kund:in)' + '<br>' +
								'EKA_GK9000' + '<br>' +
								'</div>'
						},
						{
							xtype: 'component',
							cls: 'top-verkaufer-2024-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer:innen Großkunden</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Großkunden Agentur </span>' + '<br>' +
								'SERVICEP' + '<br>' +
								'GK9000' + '<br>' +
								'EKA_GK9000' + '<br>' +
								'EKA_SERVICEP' + '<br> <br>' +
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden</span>' + '<br>' +
								'AGKKONZERN' + '<br>' +
								'AGKFAHRSCHULE' + '<br>' +
								'AGKTAXI' + '<br>' +
								'AGKPFLEGE' + '<br>' +
								'AGKBEHOERDE' + '<br>' +
								'AGKRETTUNG' + '<br>' +
								'</div>'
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
					cls: 'top-verkaufer-2024-text'
				}
			]
		}
	]
});
