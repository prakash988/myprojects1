/**
 *
 * @author adam.dressler
 * @since 07.01.2019
 */
Ext.define('SDSC.community.widgets.competition.information.CupraCompetitionInformationDetail', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscCupraCompetitionInformationDetail',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.util.Base64',
		'SDSC.i18n'
	],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	viewModel: {
		data: {
			linkHidden: true
		}
	},

	cls: 'sdsc-competition-info',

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
			xtype: 'container',
			cls: 'slider-img ateca-2019-logo'
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: 'Wettbewerbszeitraum: Kundenaufträge vom 01.12.2018 bis 28.02.2019' + '<br>' +
				'Meldung In NADIN: 01.12.2018 bis 28.02.2019' + '<br>' +
				'Meldung im SEAT VerkäuferClub: 01.12.2018 bis 06.03.2019' + '<br>' + '<br>' +
				'<span class ="text-dark-grey" style="font-size: 16px;"> MIT DEM CUPRA ATECA NACH MALLORCA </span>' + '<br>' + '<br>' +
				'Zum 10-jährigen Bestehen des SEAT VerkäuferClubs im nächsten Jahr suchen wir die besten SEAT Verkäuferinnen und Verkäufer, ' +
				'die mit dem SEAT VerkäuferClub und dem CUPRA Ateca eine unvergessliche Mallorca-Erkundung starten möchten. Ihr habt genau 3 Monate Zeit, ' +
				'mit Euren Verkäufen der SEAT Beats Sondermodelle, SEAT Tarraco und natürlich dem CUPRA Ateca Punkte zu sammeln – für den Wettbewerb zählen ausschließlich diese Modelle.'
				+ '<br>' + '<br>' +
				'Die Gewinner des Wettbewerbs können dann den CUPRA Ateca vom 05.-07. April 2019 ausgiebig auf Mallorca testen. Ob Racetrack, Offroad-Parcours oder entlang ' +
				'einer traumhaften Bucht zurück ins Hotel, jede Fahrt mit dem CUPRA Ateca wird zum einmaligen Erlebnis – getreu seinem Motto: Create your own path!' + '<br>' + '<br>' +
				'Wertungsberechtigt sind folgende Carlines:' + '<br>' +
				'SEAT Tarraco, SEAT Beats Sondermodelle, CUPRA Ateca' + '<br>' + '<br>' +
				'Wettbewerb für Verkäufer Einzelkunden und Großkunden: Es gewinnen jeweils die TOP 5 aus 4 Gewinngruppen Einzelkunden und die ' +
				'TOP 5 der Gewinngruppe Großkunden plus 10 weitere Gewinner an der Slot Machine (Start nach dem 11.03.2019).' + '<br>' + '<br>' +
				'Für den Wettbewerb zählen die Kundenaufträge von 01.12.2018 bis 28.02.2019 für folgende Kundenkategorien:' + '<br>' + '<br>'
		},
		{
			xtype: 'container',
			layout: 'hbox',
			cls: 'competition-cupra-ateca-2019',
			items: [
				{
					flex: 1,
					padding: '0, 30, 0 30',
					cls: 'competition-cupra-ateca-2019',
					style: {
						'border-right': '1px solid #a6a6a6',
						'margin-right': '25px'
					},
					html: '<span class ="text-dark-grey"> Verkäufer Einzelkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;" >' +
						'<span class ="text-dark-grey"> Private Endkunden </span>' + '<br>' +
						'PRIVAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Private Sonderabnehmer </span>' + '<br>' +
						'SA3000' + '<br>' +
						'SA7000' + '<br>' +
						'SA8100' + '<br> <br>' +
						'<span class ="text-dark-grey"> Vorführwagen Abverkauf </span>' + '<br>' +
						'DEMOCAR' + '<br>' +
						'HDLAKTIO' + '<br>' +
						'EASYO' + '<br> <br>' +
						'<span class ="text-dark-grey"> Neufahrzeuge Small Fleet </span>' + '<br>' +
						'GK9000'
						+ '</div>'
				},
				{
					flex: 1,
					cls: 'competition-cupra-ateca-2019',
					html: ' <span class ="text-dark-grey">Verkäufer Großkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;">' +
						'<span class ="text-dark-grey"> Neufahrzeuge Großkunden mit GK-Vertrag: </span>' + '<br>' +
						'GKKONZ' + '<br>' +
						'GKSEAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Neufahrzeuge Small Fleet </span>' + '<br>' +
						'GK9000' + '<br> <br>' +
						'<span class ="text-dark-grey"> Gewerbliche Sonderabnehmer </span>' + '<br>' +
						'GKBEHOER' + '<br>' +
						'GKFAHRS' + '<br>' +
						'GKKIRCHE' + '<br>' +
						'GKPFLEGE' + '<br>' +
						'GKTAXI'
						+ '</div>'
				}
			]
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '0, 30, 0 30',
			html: '<br>' + 'Gruppe 1: Verkäufer Einzelkunden & SmallFleet Index (2018) 0-119' + '<br>' +
				'Gruppe 2: Verkäufer Einzelkunden & SmallFleet Index (2018) 120-199' + '<br>' +
				'Gruppe 3: Verkäufer Einzelkunden & SmallFleet Index (2018) 200-399' + '<br>' +
				'Gruppe 4: Verkäufer Einzelkunden & SmallFleet Index (2018) 400+' + '<br>' +
				'Gruppe 5: Verkäufer Großkunden' + '<br>' + '<br>'
		},
		{
			hidden: true,
			encodeHtml: false,
			bind: {
				hidden: '{linkHidden}',
				html: '{linkHtml}'
			},
			padding: '0 0 30 30',
			cls: 'top-verkaufer-2019-text'
		}
	]
});
