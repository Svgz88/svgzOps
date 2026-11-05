FROM node:24-slim
WORKDIR /app

COPY package.json package-lock.json ./
RUN npm ci

COPY src/ src/

ARG COMMIT
RUN echo "$COMMIT" > src/commit.txt

ENV PORT=8080
EXPOSE 8080
RUN chown node:node /app
USER node
CMD ["npm", "start"]

# FROM node:24-slim är basbilden (base image): den image du bygger vidare på.
# WORKDIR /app skapar mappen /app i imagen och ställer dig i den, som cd /app.
# COPY . . kopierar allt i repots mapp in i imagen som cp . /app.
# RUN npm ci kör ett kommando när imagen byggs. Här installerar det paketet, som i build.sh.
# CMD ["npm", "start"] är kommandot som startar appen nör en container startar.
# COPY package.json package-lock.json ./ kopierar bara listan över paket. Den ändras sällan.
# ENV PORT=8080 sätter en miljövariabel i imagen. Waypoint lyssnar på PORT, som i Azure.
# EXPOSE 8080 säger att containern tar emot anrop på port 8080. Det är information, inte en inställning.
# USER node kör appen som användaren node, inte som root. Användaren finns redan i basbilden node:24-slim.
# Hittar någon ett fel i appen, får den då inte göra allt i containern. Det är minsta möjliga behörighet (least privilege), som står förklarat i Teorin i korthet.