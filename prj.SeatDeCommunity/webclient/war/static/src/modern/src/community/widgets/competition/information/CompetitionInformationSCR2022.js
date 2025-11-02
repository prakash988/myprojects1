/**
 * Snow Experience 2022 competititon Information
 *
 * @author adam.dressler
 * @since 30.09.2019
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationSCR2022', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationSCR2022',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	title: 'CUPRA DTM Racing Experience 2022',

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
			cls: 'slider-img scr-2022-logo'
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: 'Wettbewerbszeitraum: Kundenaufträge vom 15.07.– 15.09.2022<br>' +
				'Meldung in Nadin: 15.07.–15.09.2022<br>' +
				'Meldung im VerkäuferClub: 15.07.–23.09.2022<br><br>' +
				'<b>Der Wettbewerb</b><br>' +
				'<br>' +
				'CUPRA ist Racing. Competition. Die CUPRA DTM Racing Experience 2022 verbindet beide Welten. Und belohnt die 10 Besten von euch: vom 08. bis 09.10 2022. Auf dem Hockenheimring. 2 Tage volles VIP-Programm. Mit Übernachtung. GO. CHALLENGE YOURSELF.<br>' +
				'<br>' +
				'<b>Die Regeln</b><br>' +
				'<br>' +
				'Euer Weg dahin: Sammelt die nötigen Punkte rückwirkend. Vom 15.07. bis 15.09.2022. Im Wettbewerb zählen allein die Kundenaufträge für die wertungsberechtigten Carlines. Das sind dieses Mal alle CUPRA Fahrzeuge. Die Wertungspunkte ergeben sich aus der UPE. Pro volle 1.000 Euro netto gibt es 1 Punkt (z.B. UPE 37.220 Euro = 37 Punkte). Alle Teilnehmer des Wettbewerbs sind aufgeteilt in 3 Wertungsgruppen der Kategorie Verkäufer Einzelkunden. Die Gruppeneinteilung orientiert sich an der CUPRA Index-Einstufung des jeweiligen Autohauses gemäß Leistungsbonus.<br>' +
				'<br>' +
				'<b>Wertungsgruppen</b><br>' +
				'Verkäufer Einzelkunden<br>' +
				'Gruppe 1 (S) = 2 Plätze<br>' +
				'Gruppe 2 (M) = 5 Plätze<br>' +
				'Gruppe 3 (L) = 3 Plätze<br>' +
				'<br>' +
				'<b>Wertungsberechtigte Carlines</b><br>' +
				'Alle CUPRA Fahrzeuge<br>' +
				'<br>' +
				'<b>Die Kundenkategorien</b><br>' +
				'Für den Wettbewerb zählen die Kundenaufträge vom 15.07.–15.09.2022 für folgende Kundenkategorien:<br>' +
				'<br>'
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
					html: '<span class ="text-dark-grey"> Verkäufer Einzelkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;" >' +
						'<span class ="text-dark-grey"> Private Endkunden </span>' + '<br>' +
						'PRIVAT' + '<br>' +
						'FSPRIVAT' + '<br>' +
						'EKA_PRIVAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Gewerbliche Einzelkunden ohne GK-Vertrag </span>' + '<br>' +
						'GK9000' + '<br>' +
						'EKA_GK9000' + '<br> <br>' +
						'<span class ="text-dark-grey"> Private Sonderabnehmer </span>' + '<br>' +
						'SA1000' + '<br>' +
						'SA3000' + '<br>' +
						'SA7000' + '<br>' +
						'SA8100' + '<br>' +
						'EKA_SA1000' + '<br>' +
						'EKA_SA3000' + '<br>' +
						'EKA_SA7000' + '<br>' +
						'EKA_SA8100'
						+ '</div>'
				}
			]
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: '<b>' + 'Wichtig: Bitte informiert euch vor Beginn der Veranstaltung über die vor Ort geltenden Corona-Bestimmungen.' + '</b>'
		},
		{
			hidden: true,
			encodeHtml: false,
			bind: {
				hidden: '{linkHidden}',
				html: '{linkHtml}'
			},
			padding: '0 0 30 30',
			cls: 'scr-2022-text'
		}
	]

});