<!-- GSVS-REPOSITORY-MIGRATION -->
> **New repository home:** This project moved from `xboxnuker-rgb/Collection-log-completion-viewer` to
> [GSVS-UK-ACM/Collection-log-completion-viewer](https://github.com/GSVS-UK-ACM/Collection-log-completion-viewer).
> Existing GitHub links redirect here. Continue using this repository under its
> organisation address. Existing local checkouts can keep their folders.

# Collection Log Progress

<img src="icon.png" alt="Plugin icon" width="48" height="48">

[![Total installs](https://img.shields.io/endpoint?url=https://api.runelite.net/pluginhub/shields/installs/plugin/collection-log-progress)](https://runelite.net/plugin-hub/show/collection-log-progress)
[![Plugin rank](https://img.shields.io/endpoint?url=https://api.runelite.net/pluginhub/shields/rank/plugin/collection-log-progress)](https://runelite.net/plugin-hub/show/collection-log-progress)

[![Support on Patreon](https://img.shields.io/badge/Support_on-Patreon-FF424D?style=for-the-badge&logo=patreon&logoColor=white)](https://www.patreon.com/cw/GSVS_UK_ACM/shop)

Find your next Collection Log goal with coloured page names, completion percentages and filters inside the log itself.

## See progress at a glance

- **Colour names** marks unstarted pages red, partial pages orange and completed pages green.
- **Show percentages** adds whole-number progress to page and tab names. **Show 0%** and **Show 100%** can be switched off separately to reduce clutter.
- **Smooth colour scale** blends page colours as progress increases; it starts off. When colours are enabled, the five aggregate tab titles always use the smooth scale.
- Customise the **Unstarted**, **Partial**, **Completed** and **Custom** colours to suit your setup.

![Collection Log Progress sidebar and colour settings](docs/images/collection-log-progress-settings.png)

## Make a Custom category

Right-click a page name in your own Collection Log and choose **Add to Custom**. To return the page to its completion category, right-click it again and choose **Remove from Custom**.

![Right-click a Collection Log page and choose Add to Custom](docs/images/collection-log-progress-custom.png)

Custom pages use the **Custom** colour and can be hidden together with the Custom filter. Assignments are saved per RuneScape account. Completion percentages, tab totals and sort order still use your collected items.

## Choose what to work on

Use the four colour-matched **Hide** checkboxes inside the Collection Log to hide unstarted, partial, completed or custom pages. The remaining rows close up and your filter choices persist between sessions. Each category button and the Sort control can be hidden independently in the plugin settings.

- Hide completed pages to focus on missing slots.
- Hide unstarted and completed pages to revisit goals already in progress.
- Enable **Sort by completion** to put the closest pages first; **Reverse sort order** starts with the least complete.
- The compact in-log order control cycles between native order and both completion directions. Equal percentages remain alphabetical.

<table>
  <tr>
    <td><strong>Highest completion first</strong></td>
    <td><strong>Native order with completed pages hidden</strong></td>
  </tr>
  <tr>
    <td><a href="docs/images/collection-log-progress-sorted.png"><img src="docs/images/collection-log-progress-sorted.png" alt="Collection Log pages sorted from highest completion to lowest"></a></td>
    <td><a href="docs/images/collection-log-progress-filtered.png"><img src="docs/images/collection-log-progress-filtered.png" alt="Collection Log in native order with completed pages hidden"></a></td>
  </tr>
</table>

## Load your progress

Open **your own Collection Log** and click its native **Search** button once. The plugin listens for the item snapshot; until it arrives, the controls say `Click Search to load`. Click Search again whenever you want to refresh.

![Sync prompt shown until the Collection Log Search action is used](docs/images/collection-log-progress-sync.png)

The central item panel stays as it is. Collection Log data remains inside the client, with no external service or file export.

## Installation

Open RuneLite's **Configuration → Plugin Hub**, search for **Collection Log Progress** and install it. Open the plugin's settings to customise the options above.

[View on the Plugin Hub](https://runelite.net/plugin-hub/show/collection-log-progress).

## Development

See [development and implementation reference](DEVELOPMENT_REFERENCE.md) for the preserved setup instructions, technical details, testing notes and existing project documentation.

## Support

Enjoy the plugin? [Visit the GSVS UK ACM Patreon shop](https://www.patreon.com/cw/GSVS_UK_ACM/shop) to support the work.
