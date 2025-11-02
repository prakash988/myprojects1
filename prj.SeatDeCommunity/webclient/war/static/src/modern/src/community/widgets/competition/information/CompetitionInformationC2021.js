/**
 * TOP VERKÄUFER 2021 competititon Information
 *
 * @author simon.kohout
 * @since 19.12.2020
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationC2021', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationC2021',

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

	title: 'TOP VERKÄUFER 2021',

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
				cls: 'top-verkaufer-2021-image',
				width: 262,
				height: 420
			}]
		},
		{
			xtype: 'container',
			flex: 1,
			cls: 'top-verkaufer-2021-text, default-margin',
			items: [
				{
					cls: 'top-verkaufer-2021-text',
					html: '<span class ="text-dark-grey" style="font-size: 16px;">VERKÄUFERCLUB 2021</span>' + '<br>' + '<br>' +
						'Wie bereits in der Community angekündigt, konnten wir für den TOP Verkäufer Wettbewerb eine ' +
						'Lösung finden. Wir möchten daher den 110 TOP Verkäufern, basierend auf den Verkäufen des ' +
						'Vorjahres, auch in diesem Jahr einen Award überreichen. ' + '<br>' +
						'Daher gilt: Basierend auf deinen Verkäufen mit Kundenvertragsdatum vom 01.01.2021 bis zum ' +
						'31.12.2021 hast du Punkte gesammelt, um dir die Auszeichnung TOP Verkäufer zu verdienen. ' +
						'Ausnahmsweise setzen wir die 40-Tage-Regel aus, d.h. dir werden ab sofort noch nicht gemeldete ' +
						'Fahrzeuge aus 2021 im Club angezeigt, die du wie gewohnt nur noch bestätigen musst. Zeit ist dafür ' +
						'bis zum 18.02.2022.' + '<br>' + '<br>' +
						'<span class ="text-dark-grey"> So wirst Du TOP Verkäufer 2021 </span>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2021-text',
					layout: {
						type: 'hbox',
						align: 'top'
					},
					flex: 1,
					items: [
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2021-text',
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden</span> <br>' +
								'TOP 100 (mit min. 2.500 Punkten)'
						},
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2021-text',
							html: '<span class ="text-dark-grey">Großkunden Agentur</span> <br>' +
								'TOP 10 (mit min. 5.000 Punkten)'
						}
					]
				},
				{
					cls: 'top-verkaufer-2021-text',
					html: '<br>' + '<b> Diese Kundenkategorien zählen im Wettbewerb <b>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2021-text',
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
							cls: 'top-verkaufer-2021-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Private Einzelkunden </span>' + '<br>' +
								'PRIVAT' + '<br>' +
								'FSPRIVAT' + '<br>' +
								'SA8100' + '<br>' +
								'SA3000' + '<br>' +
								'SA7000' + '<br>' +
								'SERVICEP' + '<br>' +
								'GKSERVICEP' + '<br>' +
								'EKA_PRIVAT' + '<br>' +
								'SA1000' + '<br>' +
								'EKA_SA8100' + '<br>' +
								'EKA_SA3000' + '<br>' +
								'EKA_SA7000' + '<br>' +
								'EKA_SA1000' + '<br> <br>' +
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden </span>' + '<br>' +
								'GK9000' + '<br>' +
								'EKA_GK9000' + '<br> <br>' +
								'<span class ="text-dark-grey">Vorführwagen </span>' + '<br>' +
								'DEMOCAR' + '<br>' +
								'GKSFAKTIO' + '<br>' +
								'HDLAKTIO' + '<br>' +
								'HDLFLAT' + '<br>' +
								'EASYO' + '<br>' +
								'EKA_DEMOCAR' + '<br>' +
								'GKSFDEMO' + '</div>'
						},
						{
							xtype: 'component',
							cls: 'top-verkaufer-2021-text',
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
								'GKSERVICEP' + '<br>' +
								'GK9000' + '<br>' +
								'EKA_GK9000' + '<br>'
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
					cls: 'top-verkaufer-2021-text'
				}
			]
		}
	]
});
