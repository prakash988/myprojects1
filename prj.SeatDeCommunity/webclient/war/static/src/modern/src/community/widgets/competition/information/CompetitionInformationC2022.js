/**
 * TOP VERKÄUFER 2022 competititon Information
 *
 * @author marketa.jarkovska
 * @since 29.08.2022
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationC2022', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationC2022',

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

	title: 'TOP VERKÄUFER 2022',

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
				cls: 'top-verkaufer-2022-image',
				width: 262,
				height: 420
			}]
		},
		{
			xtype: 'container',
			flex: 1,
			cls: 'top-verkaufer-2022-text, default-margin',
			items: [
				{
					cls: 'top-verkaufer-2022-text',
					html: '<span class ="text-dark-grey" style="font-size: 16px;">VERKÄUFERCLUB 2022 – HIER WIRD DEINE VERKAUFSLEISTUNG BELOHNT</span>' + '<br><br>'  +
						'<b>Be one of the best – Werde SEAT I CUPRA TOP Verkäufer:in 2022.</b>' + '<br>' + '<br>' +
						'Verkaufen ist nicht nur eine Profession. Es ist eine Leidenschaft. Auch in diesem ' +
						'Jahr suchen wir wieder die erfolgreichsten unter den leidenschaftlichen ' +
						'Verkäufer:innen unserer Marken SEAT und CUPRA. Im VerkäuferClub.' + '<br>' +
						'Noch bis zum 31.12.2022 erhältst du für jeden deiner gemeldeten Kundenaufträge ' +
						'Punkte im Kampf um einen Platz unter den SEAT I CUPRA TOP 100 ' +
						'Verkäufer:innen Einzelkunden und den TOP 10 Verkäufer:innen Großkunden.' + '<br>' +
						'Es gilt: Deine Punkte werden auf Basis deiner Kundenaufträge rückwirkend vom ' +
						'01.01.2022 bis zum 31.12.2022 gezählt. Daher setzen wir die 40-Tage-Regel aus. ' +
						'Das bedeutet: Ab sofort werden dir noch nicht gemeldete Fahrzeuge aus dem ' +
						'laufenden Kalenderjahr 2022 im Club angezeigt. Diese musst du wie gewohnt nur ' +
						'noch bestätigen.<br> Dafür hast du Zeit, bis zum 11.01.2023.' +
						'Lebe deine Leidenschaft. Gib alles beim Verkauf von SEAT und CUPRA Fahrzeugen ' +
						'und sichere dir einen Platz unter den TOP Verkäufer:innen 2022.' + '<br>' +
						'Wir drücken dir die Daumen.' + '<br>' + '<br>' +
						'<span class ="text-dark-grey">So wirst du SEAT/CUPRA TOP Verkäufer 2022</span>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2022-text',
					layout: {
						type: 'hbox',
						align: 'top'
					},
					flex: 1,
					items: [
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2022-text',
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden</span> <br>' +
								'TOP 100 (mit min. 2.500 Punkten)'
						},
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2022-text',
							html: '<span class ="text-dark-grey">Verkäufer Großkunden</span> <br>' +
								'TOP 10 (mit min. 5.000 Punkten)'
						}
					]
				},
				{
					cls: 'top-verkaufer-2022-text',
					html: '<br>' + '<b>Diese Meldungen zählen auf deinem Weg zum SEAT/CUPRA TOP Verkäufer 2022</b>' + '<br>' + 'Verkäufe mit Kundenauftragsdatum vom 01.01.-31.12.2022 und Meldedatum im Club bis spätestens 11.01.2023. '
				},
				{
					cls: 'top-verkaufer-2021-text',
					html: '<br>' + '<b> Diese Kundenkategorien zählen im Wettbewerb <b>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2022-text',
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
							cls: 'top-verkaufer-2022-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Private Einzelkunden </span>' + '<br>' +
								'PRIVAT' + '<br>' +
								'EKA_PRIVAT' + '<br>' +
								'SA8100' + '<br>' +
								'SA3000' + '<br>' +
								'SA7000' + '<br>' +
								'EKA_SA1000' + '<br>' +
								'EKA_SA3000' + '<br>' +
								'EKA_SA7000' + '<br>' +
								'EKA_SA8100' + '<br>' +
								'SA1000' + '<br>' +
								'EKA_ON_PRIVAT' + '<br> <br>' +
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden </span>' + '<br>' +
								'SERVICEP' + '<br>' +
								'GK9000' + '<br>' +
								'GKSERVICEP' + '<br>' +
								'EKA_GK9000' + '<br>' +
								'EKA_GKSERVICEP' + '<br> <br>' +
								'<span class ="text-dark-grey">Vorführwagen </span>' + '<br>' +
								'DEMOCAR' + '<br>' +
								'HDLAKTIO' + '<br>' +
								'HDLFLAT' + '<br>' +
								'EASYO' + '<br>' +
								'EKA_DEMOCAR' + '<br>' +
								'GKSFDEMO' + '<br>' +
								'GKSFAKTIO' + '<br>' +
								'MOBILP' + '<br>' +
								'EKA_GKSFDEMO' + '<br>' +
								'EKA_MOBILP' + '<br>' +
								'EKA_AKTION' + '</div>'
						},
						{
							xtype: 'component',
							cls: 'top-verkaufer-2022-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Großkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Großkunden Agentur </span>' + '<br>' +
								'SERVICEP' + '<br>' +
								'GKSERVICEP' + '<br>' +
								'GK9000' + '<br>' +
								'EKA_GK9000' + '<br>' +
								'EKA_GKSERVICEP' + '<br> <br>' +
								'<span class ="text-dark-grey"> Gewerbliche Einzelkunden </span>' + '<br>' +
								'AGKKONZERN' + '<br>' +
								'AGKTEST' + '<br>' +
								'AGKFAHRSCHULE' + '<br>' +
								'AGKTAXI' + '<br>' +
								'AGKPFLEGE' + '<br>' +
								'AGKBEHOERDE' + '<br>' +
								'AGKRETTUNG' + '<br>'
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
					cls: 'top-verkaufer-2022-text'
				}
			]
		}
	]
});
