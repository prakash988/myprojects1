/**
 * TOP VERKÄUFER 2024 CUPRA competititon Information
 *
 * @author bretislav.kindl
 * @since 12.12.2023
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationCC2024', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationCC2024',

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

	title: 'TOP VERKÄUFER 2024 CUPRA',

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
				cls: 'top-verkaufer-cupra-2024-image',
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
						'<b>Ziele. Erreichen.  – Werde CUPRA TOP Verkäufer:in 2024.</b>' + '<br>' + '<br>' +
						'Stillstand ist keine Option. Setz dir Ziele. Und erreiche sie. Mit Einsatz. Leidenschaft. ' +
						'Und den eigenen Stärken. Mach mit bei unserer Challenge. Und werde CUPRA TOP ' +
						'Verkäufer:in 2024. ' + '<br>' + '<br>' +
						'Sammele vom 01.01. bis zum 31.12.2024 Punkte für jeden deiner gemeldeten ' +
						'Kundenaufträge. Beim Kampf um einen Platz unter den TOP 50 Verkäufer:innen ' +
						'Einzelkunden oder den TOP 10 Verkäufer:innen Großkunden. <br> <br>' +
						'<b>Daten</b><br> <br>'+
						'Wettbewerbszeitraum: Kundenaufträge vom 01.01. – 31.12.2024<br>' +
						'Meldung im VerkäuferClub bis 11.01.2025<br> <br>' +
						'<b>RegeIn</b><br> <br>'+
						'In den Wettbewerben zählen die Verkaufsmeldungen aller Carlines. Die ' +
						'Wertungspunkte ergeben sich aus der UPE. Pro volle 1.000 Euro netto gibt es 1 ' +
						'Punkt (z.B. UPE 37.220 Euro = 37 Punkte). Alle Teilnehmer:innen der Wettbewerbe ' +
						'sind aufgeteilt in jeweils 5 Wertungsgruppen. Davon 4 für Verkäufer:innen ' +
						'Einzelkunden. Verkäufer:innen Großkunden bilden eine eigene Gruppe. Die ' +
						'Gruppeneinteilung der Verkäufer Einzelkunden:innen orientiert sich an der CUPRA ' +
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
							html: '<span class ="text-dark-grey">CUPRA</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Vk Einzelkunden</span>' + '<br>' +
								'Gruppe S – 8' + '<br>' +
								'Gruppe M1 – 19' + '<br>' +
								'Gruppe M2 – 15' + '<br>' +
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
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden:</span> <br> <br>' +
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
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden </span>' + '<br>' +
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
								'<span class ="text-dark-grey">Großkunden Agentur</span>' + '<br>' +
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
